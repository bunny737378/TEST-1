package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class taa {
    public static final taa q;
    public static final taa t;
    public static final taa u;
    public static final taa v;
    public static final taa w;
    public static final taa x;
    public static final /* synthetic */ taa[] y;

    static {
        taa taaVar = new taa("NOT_REQUIRED", 0);
        q = taaVar;
        taa taaVar2 = new taa("CONNECTED", 1);
        t = taaVar2;
        taa taaVar3 = new taa("UNMETERED", 2);
        u = taaVar3;
        taa taaVar4 = new taa("NOT_ROAMING", 3);
        v = taaVar4;
        taa taaVar5 = new taa("METERED", 4);
        w = taaVar5;
        taa taaVar6 = new taa("TEMPORARILY_UNMETERED", 5);
        x = taaVar6;
        y = new taa[]{taaVar, taaVar2, taaVar3, taaVar4, taaVar5, taaVar6};
    }

    public static taa valueOf(String str) {
        return (taa) Enum.valueOf(taa.class, str);
    }

    public static taa[] values() {
        return (taa[]) y.clone();
    }
}
