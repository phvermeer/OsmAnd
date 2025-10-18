package net.osmand.aidl.map;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class AMapBitmap implements Parcelable {

	private Bitmap bitmap;

	public AMapBitmap(@NonNull Bitmap bitmap) {
		this.bitmap = bitmap;
	}

	public AMapBitmap(Parcel in) {
		readFromParcel(in);
	}

	public Bitmap getBitmap() {
		return bitmap;
	}

	public static final Creator<AMapBitmap> CREATOR = new
			Creator<AMapBitmap>() {
				public AMapBitmap createFromParcel(Parcel in) {
					return new AMapBitmap(in);
				}

				public AMapBitmap[] newArray(int size) {
					return new AMapBitmap[size];
				}
			};

	public void writeToParcel(Parcel out, int flags) {
		out.writeParcelable(bitmap, flags);
	}

	private void readFromParcel(Parcel in) {
		bitmap = in.readParcelable(Bitmap.class.getClassLoader());
	}

	public int describeContents() {
		return 0;
	}
}
