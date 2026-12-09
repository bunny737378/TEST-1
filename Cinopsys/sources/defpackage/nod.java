package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class nod {
    public static final nod q;
    public static final nod t;
    public static final nod u;
    public static final /* synthetic */ nod[] v;

    static {
        nod nodVar = new nod("NETWORK_UNMETERED", 0);
        q = nodVar;
        nod nodVar2 = new nod("DEVICE_IDLE", 1);
        t = nodVar2;
        nod nodVar3 = new nod("DEVICE_CHARGING", 2);
        u = nodVar3;
        v = new nod[]{nodVar, nodVar2, nodVar3};
    }

    public static nod valueOf(String str) {
        return (nod) Enum.valueOf(nod.class, str);
    }

    public static nod[] values() {
        return (nod[]) v.clone();
    }
}
