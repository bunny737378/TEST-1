package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class wkb {
    public static final wkb q;
    public static final wkb t;
    public static final wkb u;
    public static final wkb v;
    public static final wkb w;
    public static final wkb x;
    public static final /* synthetic */ wkb[] y;

    static {
        wkb wkbVar = new wkb("UNKNOWN", 0);
        q = wkbVar;
        wkb wkbVar2 = new wkb("INVALID_PARAMETER_IN_REQUEST", 1);
        t = wkbVar2;
        wkb wkbVar3 = new wkb("HTML_5_PLAYER", 2);
        u = wkbVar3;
        wkb wkbVar4 = new wkb("VIDEO_NOT_FOUND", 3);
        v = wkbVar4;
        wkb wkbVar5 = new wkb("VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER", 4);
        w = wkbVar5;
        wkb wkbVar6 = new wkb("REQUEST_MISSING_HTTP_REFERER", 5);
        x = wkbVar6;
        y = new wkb[]{wkbVar, wkbVar2, wkbVar3, wkbVar4, wkbVar5, wkbVar6};
    }

    public static wkb valueOf(String str) {
        return (wkb) Enum.valueOf(wkb.class, str);
    }

    public static wkb[] values() {
        return (wkb[]) y.clone();
    }
}
