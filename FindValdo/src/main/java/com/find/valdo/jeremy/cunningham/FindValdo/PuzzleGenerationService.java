package com.find.valdo.jeremy.cunningham.FindValdo;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.SQLOutput;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import okhttp3.OkHttpClient;

import okhttp3.*;

// finding Valdo is the name of the application
// Import notes AWT is Abstract Window Toolkit creates GUIs.
// javax.imageio is a library for reading and writing image files.
public class PuzzleGenerationService {
    private final String openAiApiKey = System.getenv("OPENAI_API_KEY");
    private final OkHttpClient http = new OkHttpClient.Builder()
            .connectTimeout(600, TimeUnit.SECONDS)
            .readTimeout(600, TimeUnit.SECONDS)
            .writeTimeout(600, TimeUnit.SECONDS)
            .build();

    // generate method that returns a GeneratedPuzzle object
    public GeneratedPuzzle generate(String theme, int width, int height) throws IOException, InterruptedException {
        BufferedImage background = generateBackground(theme, width, height);
//        BufferedImage sprite = loadCharacterSprite(); // e.g., from classpath: /static/character.png

        int spriteW = Math.max(24, width / 20); // difficulty control
//        int spriteH = (int) ((double)spriteW / sprite.getWidth() * sprite.getHeight());
//        Image scaled = sprite.getScaledInstance(spriteW, spriteH, Image.SCALE_SMOOTH);

        // Random placement keeping sprite fully inside image
//        int x = (int)(Math.random() * (width - spriteW));
//        int y = (int)(Math.random() * (height - spriteH));
        int x = (int)(Math.random() * (width));
        int y = (int)(Math.random() * (height));
        // Composite
        BufferedImage finalImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = finalImage.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(background, 0, 0, null);
//        g.drawImage(scaled, x, y, null);
        g.dispose();

        // Persist
        String id = UUID.randomUUID().toString();
        File out = new File("storage/" + id + ".png");
        out.getParentFile().mkdirs();
        ImageIO.write(finalImage, "png", out);

        // Store metadata somewhere persistent; here we return it
        return new GeneratedPuzzle(id, out.getAbsolutePath(), x, y, 40, 40);
    }
//"' scene, many tiny elements, birds eye view as if from high up looking at the ground,no visible clouds, no text, no watermark, illustration style like finding Waldo'"

    private BufferedImage generateBackground(String theme, int width, int height) throws IOException {
        String prompt = "a cat";
        String requestBody = "{"
                             + "\"model\":\"gpt-image-1\","
                             + "\"prompt\": \"a cute cat\","
                             + "\"size\":\"1024x1024\""
                             + "}";
        System.out.println(requestBody);
        Request req = new Request.Builder()
                .url("https://api.openai.com/v1/images/generations")
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + openAiApiKey)
                .post(RequestBody.create(requestBody, MediaType.parse("application/json")))
                .build();

        try (Response res = http.newCall(req).execute()) {
            if (!res.isSuccessful()) throw new IOException("OpenAI error: " + res.code() + " " + res.message());
            String json = res.body().string();
            String base64 = extractFirstB64Image(json); // parse JSON properly with Jackson/Gson
            byte[] bytes = Base64.getDecoder().decode(base64);
            try (InputStream in = new ByteArrayInputStream(bytes)) {
                return ImageIO.read(in);
            }
        }
    }

    private BufferedImage loadCharacterSprite() throws IOException {
        try (InputStream in = getClass().getResourceAsStream("/resources/sprites/character.png")) {
            if (in == null) throw new FileNotFoundException("sprite not found");
            return ImageIO.read(in);
        }
    }

    private static String quote(String s) { return "\"" + s.replace("\"", "\\\"") + "\""; }

    // TODO: use a real JSON parser
    private static String extractFirstB64Image(String json) {
        int i = json.indexOf("\"b64_json\"");
        int start = json.indexOf("\"", i + 10) + 1;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }


    public static class GeneratedPuzzle {
        public final String id;
        public final String path;
        public final int x;
        public final int y;
        public final int w;
        public final int h;
        public GeneratedPuzzle(String id, String path, int x, int y, int w, int h) {
            this.id = id; this.path = path; this.x = x; this.y = y; this.w = w; this.h = h;
        }
    }
}

