package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class esi {
    public static final okb q;
    public static final esi t;
    public static final esi u;
    public static final esi v;
    public static final /* synthetic */ esi[] w;
    public static final /* synthetic */ ws4 x;

    static {
        esi esiVar = new esi("FLEXIBLE", 0);
        t = esiVar;
        esi esiVar2 = new esi("IMMEDIATE", 1);
        u = esiVar2;
        esi esiVar3 = new esi("NONE", 2);
        v = esiVar3;
        esi[] esiVarArr = {esiVar, esiVar2, esiVar3};
        w = esiVarArr;
        x = new ws4(esiVarArr);
        q = new okb((byte) 27);
    }

    public static esi valueOf(String str) {
        return (esi) Enum.valueOf(esi.class, str);
    }

    public static esi[] values() {
        return (esi[]) w.clone();
    }
}
