package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vph {
    public static final vph q;
    public static final vph t;
    public static final vph u;
    public static final /* synthetic */ vph[] v;

    static {
        vph vphVar = new vph("Uninitialized", 0);
        q = vphVar;
        vph vphVar2 = new vph("Detached", 1);
        t = vphVar2;
        vph vphVar3 = new vph("Attached", 2);
        u = vphVar3;
        v = new vph[]{vphVar, vphVar2, vphVar3};
    }

    public static vph valueOf(String str) {
        return (vph) Enum.valueOf(vph.class, str);
    }

    public static vph[] values() {
        return (vph[]) v.clone();
    }
}
