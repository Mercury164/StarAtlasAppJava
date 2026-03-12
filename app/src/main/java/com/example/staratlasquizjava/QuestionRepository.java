package com.example.staratlasquizjava;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class QuestionRepository {
    public static List<Question> load(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(context.getAssets().open("questions.json"), StandardCharsets.UTF_8)
            );
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            br.close();

            JSONObject root = new JSONObject(sb.toString());
            JSONArray arr = root.getJSONArray("questions");
            List<Question> out = new ArrayList<>();

            for (int i = 0; i < arr.length(); i++) {
                JSONObject q = arr.getJSONObject(i);
                String id = q.getString("id");
                String title = q.getString("title");
                String image = q.getString("image");

                JSONArray opts = q.getJSONArray("options");
                List<String> options = new ArrayList<>();
                for (int k = 0; k < opts.length(); k++) options.add(opts.getString(k));

                int correct = q.getInt("correctIndex");
                out.add(new Question(id, title, image, options, correct));
            }
            return out;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
