package es.ruben.casfidapp.ui.user_activity;

import android.app.Dialog;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.StyleSpan;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.BarcodeFormat;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import dagger.hilt.android.AndroidEntryPoint;
import es.ruben.casfidapp.R;
import es.ruben.casfidapp.domain.model.RandomUserDomain;
import es.ruben.casfidapp.util.Constants;

@AndroidEntryPoint
public class UserDetailActivity extends AppCompatActivity {

    private ImageView imgUser;
    private TextView tvName, tvEmail, tvCell, tvAddress, tvGender, tvDob, tvRegistered, tvPhone, tvNationality;
    private Button btnAddOrOpen;

    private RandomUserDomain user;
    private ActivityResultLauncher<Intent> addContactLauncher;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_detail);

        imgUser = findViewById(R.id.img_user_large);
        tvName = findViewById(R.id.tv_name_detail);
        tvEmail = findViewById(R.id.tv_email_detail);
        tvCell = findViewById(R.id.tv_cell_detail);
        tvAddress = findViewById(R.id.tv_location_detail);
        tvGender = findViewById(R.id.tv_gender_detail);
        tvDob = findViewById(R.id.tv_dob_detail);
        tvRegistered = findViewById(R.id.tv_registered_detail);
        tvPhone = findViewById(R.id.tv_phone_detail);
        tvNationality = findViewById(R.id.tv_nat_detail);
        btnAddOrOpen = findViewById(R.id.btn_add_contact);

        user = (RandomUserDomain) getIntent().getSerializableExtra(Constants.USER);

        if (user != null) {
            bindUserData(user);
        }

        addContactLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> updateButtonState()
        );

        ImageView ivQrIcon = findViewById(R.id.iv_qr_icon);
        ivQrIcon.setOnClickListener(v -> {
            // Crear el vCard
            String vCard = createVCard(user);
            Bitmap qrBitmap = generateQRCode(vCard);
            if (qrBitmap != null) {
                // Mostrar en un diálogo
                showQrDialog(qrBitmap);
            }
        });


        updateButtonState();
    }

    private void bindUserData(RandomUserDomain user) {
        tvName.setText(user.getName().getFirst() + " " + user.getName().getLast());
        tvEmail.setText(user.getEmail());
        tvCell.setText(user.getCellNumber());

        String location = user.getLocation().getStreet().getName()  + " " + user.getLocation().getStreet().getNumber() +
                ", " + user.getLocation().getPostcode() + ", " + user.getLocation().getCity() +
                ", " + user.getLocation().getState() + ", " + user.getLocation().getCountry();
        setBoldLabel(tvAddress, R.string.address_format, location);
        setBoldLabel(tvGender, R.string.gender_format, user.getGender());
        setBoldLabel(tvDob, R.string.fecha_nacimiento_format, formatDate(user.getDob().getDate()));
        setBoldLabel(tvRegistered, R.string.fecha_alta_format, formatDate(user.getRegistered().getDate()));
        setBoldLabel(tvPhone, R.string.phone_format, user.getPhoneNumber());
        setBoldLabel(tvNationality, R.string.nationality_format, user.getNationality());

        Picasso.get()
                .load(user.getPicture().getLarge())
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(imgUser);
    }

    private void updateButtonState() {
        if (isContactExists(user.getCellNumber())) {
            btnAddOrOpen.setText("Abrir en Contactos");
            btnAddOrOpen.setOnClickListener(v -> openContact(user.getCellNumber()));
        } else {
            btnAddOrOpen.setText("Agregar a contactos");
            btnAddOrOpen.setOnClickListener(v -> addContact(user));
        }
    }

    private boolean isContactExists(String phone) {
        Uri lookupUri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
                Uri.encode(phone));
        String[] projection = {ContactsContract.PhoneLookup._ID};
        Cursor cursor = getContentResolver().query(lookupUri, projection, null, null, null);
        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    private void addContact(RandomUserDomain user) {
        String fullName = user.getName().getFirst() + " " + user.getName().getLast();
        String postal = user.getLocation().getStreet().getName() + " " +
                user.getLocation().getStreet().getNumber() + ", " +
                user.getLocation().getPostcode() + ", " +
                user.getLocation().getCity() + ", " +
                user.getLocation().getState() + ", " +
                user.getLocation().getCountry();

        Intent intent = new Intent(ContactsContract.Intents.Insert.ACTION);
        intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);
        intent.putExtra(ContactsContract.Intents.Insert.NAME, fullName);
        intent.putExtra(ContactsContract.Intents.Insert.PHONE, user.getCellNumber());
        intent.putExtra(ContactsContract.Intents.Insert.EMAIL, user.getEmail());
        intent.putExtra(ContactsContract.Intents.Insert.POSTAL, postal);

        addContactLauncher.launch(intent);
    }

    private void openContact(String phone) {
        Uri contactUri = getContactUriByPhone(phone);
        if (contactUri != null) {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(contactUri);
            startActivity(intent);
        }
    }

    private Uri getContactUriByPhone(String phone) {
        Uri lookupUri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
                Uri.encode(phone)
        );
        String[] projection = {ContactsContract.PhoneLookup._ID};
        Cursor cursor = getContentResolver().query(lookupUri, projection, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                long contactId = cursor.getLong(cursor.getColumnIndexOrThrow(ContactsContract.PhoneLookup._ID));
                cursor.close();
                return Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_URI, String.valueOf(contactId));
            }
            cursor.close();
        }
        return null;
    }

    private Bitmap generateQRCode(String vCard) {
        try {
            BarcodeEncoder encoder = new BarcodeEncoder();
            return encoder.encodeBitmap(vCard, BarcodeFormat.QR_CODE, 400, 400);
        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void showQrDialog(Bitmap qrBitmap) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_qr_code);

        ImageView ivQr = dialog.findViewById(R.id.iv_qr_code);
        ivQr.setImageBitmap(qrBitmap);

        dialog.show();
    }

    private String createVCard(RandomUserDomain user) {
        return "BEGIN:VCARD\n" +
                "VERSION:3.0\n" +
                "N:" + user.getName().getLast() + ";" + user.getName().getFirst() + "\n" +
                "FN:" + user.getName().getFirst() + " " + user.getName().getLast() + "\n" +
                "TEL;TYPE=CELL:" + user.getCellNumber() + "\n" +
                "EMAIL:" + user.getEmail() + "\n" +
                "ADR;TYPE=HOME:;;" +
                user.getLocation().getStreet().getName() + " " + user.getLocation().getStreet().getNumber() + ";" +
                user.getLocation().getCity() + ";" +
                user.getLocation().getState() + ";" +
                user.getLocation().getPostcode() + ";" +
                user.getLocation().getCountry() + "\n" +
                "END:VCARD";
    }

    private void setBoldLabel(TextView textView, @StringRes int labelRes, String value) {
        String label = getString(labelRes);
        SpannableStringBuilder ssb = new SpannableStringBuilder();
        ssb.append(label);
        ssb.setSpan(new StyleSpan(Typeface.BOLD), 0, label.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        ssb.append(value);
        textView.setText(ssb);
    }

    private String formatDate(String isoDate) {
        try {
            SimpleDateFormat iso = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
            Date date = iso.parse(isoDate);

            SimpleDateFormat desired = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
            return desired.format(date);
        } catch (Exception e) {
            e.printStackTrace();
            return isoDate; // fallback en caso de error
        }
    }
}
