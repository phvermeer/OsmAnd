package net.osmand.aidl.map;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import net.osmand.core.android.MapRendererContext;
import net.osmand.data.LatLon;
import net.osmand.plus.OsmandApplication;
import net.osmand.plus.myplaces.tracks.MapBitmapDrawer;
import net.osmand.plus.myplaces.tracks.MapBitmapDrawerListener;
import net.osmand.plus.myplaces.tracks.MapDrawParams;
import net.osmand.data.RotatedTileBox;
import net.osmand.plus.render.RendererRegistry;
import net.osmand.plus.settings.backend.OsmandSettings;
import net.osmand.plus.views.OsmandMapTileView;
import net.osmand.plus.views.corenative.NativeCoreContext;
import net.osmand.render.RenderingRulesStorage;

public class MapDrawer extends MapBitmapDrawer {

    protected LatLon location;
    protected int zoomLevel;

    public MapDrawer(@NonNull OsmandApplication app, @NonNull MapDrawParams params, LatLon location, int zoomLevel) {
        super(app, new MapDrawParams(params.density, params.widthPixels, params.heightPixels));
        this.location = location;
        this.zoomLevel = zoomLevel;
    }

    @Override
    public void notifyDrawn(boolean success) {
        if(success){
            for (MapBitmapDrawerListener listener : listeners) {
                listener.onBitmapDrawn(mapBitmap);
            }
        }
    }

    @Nullable
    public LatLon getLocation() {
        return location;
    }

    public void setLocation(@Nullable LatLon location) {
        this.location = location;
    }

    public void setZoom(int zoomLevel){
        this.zoomLevel = zoomLevel;
    }
    public int getZoom(){
        return zoomLevel;
    }

    protected void createTileBox() {
        tileBox = new RotatedTileBox.RotatedTileBoxBuilder()
                .setLocation(location.getLatitude(), location.getLongitude())
                .setZoom(zoomLevel)
                .density(params.density)
                .setMapDensity(params.density)
                .setPixelDimensions(params.widthPixels, params.heightPixels, 0.5f, 0.5f).build();
    }
}