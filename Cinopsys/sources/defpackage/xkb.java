package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class xkb {
    public static final xkb q;
    public static final xkb t;
    public static final xkb u;
    public static final xkb v;
    public static final xkb w;
    public static final xkb x;
    public static final xkb y;
    public static final /* synthetic */ xkb[] z;

    static {
        xkb xkbVar = new xkb("UNKNOWN", 0);
        q = xkbVar;
        xkb xkbVar2 = new xkb("UNSTARTED", 1);
        t = xkbVar2;
        xkb xkbVar3 = new xkb("ENDED", 2);
        u = xkbVar3;
        xkb xkbVar4 = new xkb("PLAYING", 3);
        v = xkbVar4;
        xkb xkbVar5 = new xkb("PAUSED", 4);
        w = xkbVar5;
        xkb xkbVar6 = new xkb("BUFFERING", 5);
        x = xkbVar6;
        xkb xkbVar7 = new xkb("VIDEO_CUED", 6);
        y = xkbVar7;
        z = new xkb[]{xkbVar, xkbVar2, xkbVar3, xkbVar4, xkbVar5, xkbVar6, xkbVar7};
    }

    public static xkb valueOf(String str) {
        return (xkb) Enum.valueOf(xkb.class, str);
    }

    public static xkb[] values() {
        return (xkb[]) z.clone();
    }
}
