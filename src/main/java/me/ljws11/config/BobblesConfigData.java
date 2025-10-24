package me.ljws11.config;

import com.google.gson.annotations.SerializedName;

public class BobblesConfigData {
    @SerializedName("view_bobbing")
    public boolean viewBobbing = true;

    @SerializedName("screen_bobbing")
    public boolean screenBobbing = false;

    @SerializedName("screen_bobbing_multiplier")
    public float screenBobbingMultiplier = 1.0F;
}