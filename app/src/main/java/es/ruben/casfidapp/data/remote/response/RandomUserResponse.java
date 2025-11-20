package es.ruben.casfidapp.data.remote.response;

import java.util.List;

import es.ruben.casfidapp.data.remote.dto.RandomUserDto;

public class RandomUserResponse {
    private List<RandomUserDto> results;

    public RandomUserResponse(List<RandomUserDto> results) {
        this.results = results;
    }

    public List<RandomUserDto> getResults() {
        return results;
    }

    public void setResults(List<RandomUserDto> results) {
        this.results = results;
    }
}
