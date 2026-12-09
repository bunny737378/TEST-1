package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class gqc {
    public static final gqc q;
    public static final gqc t;
    public static final gqc u;
    public static final /* synthetic */ gqc[] v;

    static {
        gqc gqcVar = new gqc("ENDTHUMB", 0);
        q = gqcVar;
        gqc gqcVar2 = new gqc("STARTTHUMB", 1);
        t = gqcVar2;
        gqc gqcVar3 = new gqc("TRACK", 2);
        u = gqcVar3;
        v = new gqc[]{gqcVar, gqcVar2, gqcVar3};
    }

    public static gqc valueOf(String str) {
        return (gqc) Enum.valueOf(gqc.class, str);
    }

    public static gqc[] values() {
        return (gqc[]) v.clone();
    }
}
