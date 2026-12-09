package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vaa {
    public static final vaa q;
    public static final /* synthetic */ vaa[] t;

    static {
        vaa vaaVar = new vaa("APPEARANCE", 0);
        q = vaaVar;
        t = new vaa[]{vaaVar};
    }

    public static vaa valueOf(String str) {
        return (vaa) Enum.valueOf(vaa.class, str);
    }

    public static vaa[] values() {
        return (vaa[]) t.clone();
    }
}
