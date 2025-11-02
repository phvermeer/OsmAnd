package net.osmand.aidl.map;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

import net.osmand.data.LatLon;

public class MapBitmapParams implements Parcelable {

	private double latitude;
	private double longitude;
	private int zoomLevel;
	private float density;
	private int widthPixels;
	private int heightPixels;
	private String renderer;

	public MapBitmapParams(double latitude, double longitude, int zoomLevel, float density, int widthPixels, int heightPixels, String renderer) {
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

	public static final Creator<MapBitmapParams> CREATOR = new
			Creator<MapBitmapParams>() {
				public MapBitmapParams createFromParcel(Parcel in) {
					return new MapBitmapParams(in);
				}

				public MapBitmapParams[] newArray(int size) {
					return new MapBitmapParams[size];
				}
			};

	public double getLatitude() {
		return latitude;
	}
	public double getLongitude() { return longitude; }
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

	public String getRenderer() { return renderer; }

	public void writeToParcel(Parcel out, int flags) {
		out.writeDouble(latitude);
		out.writeDouble(longitude);
		out.writeFloat(density);
		out.writeInt(zoomLevel);
		out.writeInt(widthPixels);
		out.writeInt(heightPixels);
		out.writeString(renderer);
	}

	private void readFromParcel(Parcel in) {
		latitude = in.readDouble();
		longitude = in.readDouble();
		zoomLevel = in.readInt();
		density = in.readFloat();
		widthPixels = in.readInt();
		heightPixels = in.readInt();
		renderer = in.readString();
	}

	public int describeContents() {
		return 0;
	}
}