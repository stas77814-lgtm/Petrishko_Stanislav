package semester1.practice14.homework;

import java.util.LinkedHashMap;
import java.util.Map;
abstract class MediaAsset {
    private final String assetId;
    private final String title;
    private final double sizeMb;
    public MediaAsset(String assetId, String title, double sizeMb) {
        this.assetId = assetId;
        this.title = title;
        this.sizeMb = sizeMb;
    }
    public String getAssetId() {
        return assetId;
    }
    public String getTitle() {
        return title;
    }
    public double getSizeMb() {
        return sizeMb;
    }
    public abstract String getMediaType();
    public abstract String getPlaybackInfo();
    @Override
    public String toString() {
        return "[" + getMediaType() + "] " + assetId + " | " + title + " | " + getPlaybackInfo() + " | " + sizeMb + " МБ";
    }
}
class VideoClip extends MediaAsset {
    private final String resolution;
    private final int durationSec;
    public VideoClip(String assetId, String title, double sizeMb, String resolution, int durationSec) {
        super(assetId, title, sizeMb);
        this.resolution = resolution;
        this.durationSec = durationSec;
    }
    @Override
    public String getMediaType() {
        return "VIDEO";
    }
    @Override
    public String getPlaybackInfo() {
        return resolution + ", " + durationSec + " сек";
    }
}
class AudioTrack extends MediaAsset {
    private final int bitrateKbps;
    private final String artist;
    public AudioTrack(String assetId, String title, double sizeMb, int bitrateKbps, String artist) {
        super(assetId, title, sizeMb);
        this.bitrateKbps = bitrateKbps;
        this.artist = artist;
    }
    @Override
    public String getMediaType() {
        return "AUDIO";
    }
    @Override
    public String getPlaybackInfo() {
        return artist + ", " + bitrateKbps + " kbps";
    }}
class LruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;
    private int hits = 0;
    private int misses = 0;
    private int evictions = 0;
    public LruCache(int maxCapacity) {
        super(maxCapacity, 0.75f, true);
        this.maxCapacity = (maxCapacity > 0) ? maxCapacity : 1;
    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        if (size() > maxCapacity) {
            evictions++;
            System.out.println("Витіснено: " + eldest.getKey());
            return true;
        }
        return false;
    }
    public V fetch(K key) {
        V val = super.get(key);
        if (val != null) {
            hits++;
        } else {
            misses++;
        }
        return val;
    }
    public int getHits() {
        return hits;
    }
    public int getMisses() {
        return misses;
    }
    public int getEvictions() {
        return evictions;
    }
    public double getHitRate() {
        if (hits + misses == 0) {
            return 0.0;}
        return Math.round(((hits * 100.0) / (hits + misses)) * 100.0) / 100.0;
    }
}
public class Task3GenericCacheEngine {
    public static void main(String[] args) {
        LruCache<String, MediaAsset> mediaCache = new LruCache<>(3);
        mediaCache.put("VID-01", new VideoClip("VID-01", "Java Generics Lecture", 420.5, "1080p", 2700));
        mediaCache.put("AUD-01", new AudioTrack("AUD-01", "Lo-Fi Coding Beats", 18.4, 320, "SynthWave Studio"));
        mediaCache.put("VID-02", new VideoClip("VID-02", "Big-O Visualization", 315.0, "4K", 1450));
        System.out.println("Порядок ключів: " + mediaCache.keySet());
        System.out.println("Пошук VID-01: " + mediaCache.fetch("VID-01"));
        System.out.println("Пошук UNKNOWN: " + mediaCache.fetch("UNKNOWN"));
        mediaCache.put("AUD-02", new AudioTrack("AUD-02", "Tech Podcast Ep.14", 45.6, 192, "DevTalk UA"));
        System.out.println("Пошук VID-02: " + mediaCache.fetch("VID-02"));
        mediaCache.put("VID-03", new VideoClip("VID-03", "Map Internals Deep Dive", 510.0, "1080p", 3120));
        double totalMb = 0;
        for (MediaAsset m : mediaCache.values()) {
            System.out.println(m);
            totalMb += m.getSizeMb();}
        System.out.println("Загальний обсяг МБ: " + Math.round(totalMb * 10.0) / 10.0);
        System.out.println("Hits=" + mediaCache.getHits() + ", Misses=" + mediaCache.getMisses() + ", HitRate=" + mediaCache.getHitRate() + "%, Evictions=" + mediaCache.getEvictions());
    }
}