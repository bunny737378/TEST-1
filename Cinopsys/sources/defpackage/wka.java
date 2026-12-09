package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wka {
    public static final wka q;
    public static final wka t;
    public static final wka u;
    public static final /* synthetic */ wka[] v;

    static {
        wka wkaVar = new wka("NO_OP", 0);
        q = wkaVar;
        wka wkaVar2 = new wka("ADD", 1);
        t = wkaVar2;
        wka wkaVar3 = new wka("REMOVE", 2);
        u = wkaVar3;
        v = new wka[]{wkaVar, wkaVar2, wkaVar3};
    }

    public static wka valueOf(String str) {
        return (wka) Enum.valueOf(wka.class, str);
    }

    public static wka[] values() {
        return (wka[]) v.clone();
    }
}
