package com.example.appnotas;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Traductor {

    private static final String BASE_URL = "https://api.mymemory.translated.net/";

    private static final Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    private static final TranslateService service =
            retrofit.create(TranslateService.class);

    public static void traducir(String from, String to, String texto, TraductorCallback callback) {

        String langPair = from + "|" + to;

        Call<TranslationResponse> call = service.translate(texto, langPair);

        call.enqueue(new Callback<TranslationResponse>() {
            @Override
            public void onResponse(Call<TranslationResponse> call, Response<TranslationResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    callback.onTraducido(response.body().responseData.translatedText);
                } else {
                    callback.onError("Error en traducción");
                }
            }

            @Override
            public void onFailure(Call<TranslationResponse> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }
}
