package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {

    private List<String> history;

    public HistoryManager() {

        history = new ArrayList<>();

    }


    public void addSearch(String city) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("hh:mm a");

        String time =
                LocalDateTime.now()
                        .format(formatter);

        history.add(0, time + " - " + city);

    }


    public List<String> getHistory() {

        return history;

    }

}