package com.androworld.photoeditor.Util;

import android.app.Activity;
import android.content.Context;

import androidx.annotation.NonNull;

import com.androworld.photoeditor.R;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class Ads {


    public static InterstitialAd mInterstitialAd;

    public static void LoadAd(Context context) {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(context, context.getResources().getString(R.string.interstitial), adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                mInterstitialAd = interstitialAd;
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                mInterstitialAd = null;
            }
        });
    }

    public static void Loadd(final Activity activity, final Ad_lisoner ad_lisoner) {
        if (mInterstitialAd != null) {
            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    mInterstitialAd = null;
                    LoadAd(activity);
                    ad_lisoner.onSucssec(null);
                }

                @Override
                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    mInterstitialAd = null;
                    ad_lisoner.onun();
                }
            });
            mInterstitialAd.show(activity);
        } else {
            ad_lisoner.onun();
        }
    }

    public interface Ad_lisoner {
        void onSucssec(InterstitialAd mInterstitialAd);

        void onun();
    }

}
