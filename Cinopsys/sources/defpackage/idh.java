package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class idh {
    public static final idh q;
    public static final idh t;
    public static final /* synthetic */ idh[] u;

    static {
        idh idhVar = new idh("STACK", 0);
        q = idhVar;
        idh idhVar2 = new idh("SIDE", 1);
        t = idhVar2;
        u = new idh[]{idhVar, idhVar2};
    }

    public static idh valueOf(String str) {
        return (idh) Enum.valueOf(idh.class, str);
    }

    public static idh[] values() {
        return (idh[]) u.clone();
    }
}
