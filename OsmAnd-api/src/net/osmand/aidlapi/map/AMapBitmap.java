package net.osmand.aidlapi.map;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;

import androidx.annotation.NonNull;

import net.osmand.aidlapi.AidlParams;

public class AMapBitmap extends AidlParams {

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

	public static final Creator<AMapBitmap> CREATOR = new Creator<AMapBitmap>() {
		@Override
		public AMapBitmap createFromParcel(Parcel in) {
			return new AMapBitmap(in);
		}

		@Override
		public AMapBitmap[] newArray(int size) {
			return new AMapBitmap[size];
		}
	};

	@Override
	public void writeToBundle(Bundle bundle) {
		bundle.putParcelable("bitmap", bitmap);
	}

	@Override
	protected void readFromBundle(Bundle bundle) {
		bundle.setClassLoader(Bitmap.class.getClassLoader());
		bitmap = bundle.getParcelable("bitmap");
	}
}