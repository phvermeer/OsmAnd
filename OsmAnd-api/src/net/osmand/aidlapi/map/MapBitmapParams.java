package net.osmand.aidlapi.map;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;

import net.osmand.aidlapi.AidlParams;

public class MapBitmapParams extends AidlParams {

    private double latitude;
    private double longitude;
    private int zoomLevel;
    private float density;
    private int widthPixels;
    private int heightPixels;
    private String renderer;

    public MapBitmapParams(double latitude, double longitude , int zoomLevel, float density, int widthPixels, int heightPixels, String renderer) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.zoomLevel = zoomLevel;
        this.density = density;
        this.widthPixels = widthPixels;
        this.heightPixels = heightPixels;
        this.renderer = renderer;
    }

    public MapBitmapParams(Parcel in) {
        readFromParcel(in);
    }

    public static final Creator<MapBitmapParams> CREATOR = new Creator<MapBitmapParams>() {
        @Override
        public MapBitmapParams createFromParcel(Parcel in) {
            return new MapBitmapParams(in);
        }

        @Override
        public MapBitmapParams[] newArray(int size) {
            return new MapBitmapParams[size];
        }
    };

    public double getLatitude() { return latitude; }
    public double getLongitude() {
        return longitude;
    }
    public int getZoomLevel() {
        return zoomLevel;
    }
    public float getDensity() {
        return density;
    }
    public int getWidthPixels() {
        return widthPixels;
    }
    public int getHeightPixels() {
        return heightPixels;
    }
    public String getRenderer() {
        return renderer;
    }

    @Override
    public void writeToBundle(Bundle bundle) {
        bundle.putDouble("latitude", latitude);
        bundle.putDouble("longitude", longitude);
        bundle.putInt("zoomLevel", zoomLevel);
        bundle.putFloat("density", density);
        bundle.putInt("widthPixels", widthPixels);
        bundle.putInt("heightPixels", heightPixels);
        bundle.putString("renderer", renderer);
    }

    @Override
    protected void readFromBundle(Bundle bundle) {
        bundle.setClassLoader(Uri.class.getClassLoader());

        latitude = bundle.getDouble("latitude");
        longitude = bundle.getDouble("longitude");
        zoomLevel = bundle.getInt("zoomLevel");
        density = bundle.getFloat("density");
        widthPixels = bundle.getInt("widthPixels");
        heightPixels = bundle.getInt("heightPixels");
        renderer = bundle.getString("renderer");
    }
}