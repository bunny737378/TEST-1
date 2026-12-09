package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class lrc {
    public static final krc Companion;
    public static final zj7 q;
    public static final lrc t;
    public static final lrc u;
    public static final lrc v;
    public static final lrc w;
    public static final lrc x;
    public static final /* synthetic */ lrc[] y;
    public static final /* synthetic */ ws4 z;

    static {
        lrc lrcVar = new lrc("ALL", 0);
        t = lrcVar;
        lrc lrcVar2 = new lrc("MOVIES", 1);
        u = lrcVar2;
        lrc lrcVar3 = new lrc("SHOWS", 2);
        v = lrcVar3;
        lrc lrcVar4 = new lrc("SEASONS", 3);
        w = lrcVar4;
        lrc lrcVar5 = new lrc("EPISODES", 4);
        x = lrcVar5;
        lrc[] lrcVarArr = {lrcVar, lrcVar2, lrcVar3, lrcVar4, lrcVar5};
        y = lrcVarArr;
        z = new ws4(lrcVarArr);
        Companion = new krc();
        q = e77.H(ip7.t, new noc((byte) 5));
    }

    public static lrc valueOf(String str) {
        return (lrc) Enum.valueOf(lrc.class, str);
    }

    public static lrc[] values() {
        return (lrc[]) y.clone();
    }
}
