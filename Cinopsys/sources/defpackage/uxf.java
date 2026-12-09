package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class uxf {
    public static final uxf q;
    public static final /* synthetic */ uxf[] t;
    public static final /* synthetic */ ws4 u;

    static {
        uxf uxfVar = new uxf("RANK", 0);
        q = uxfVar;
        uxf[] uxfVarArr = {uxfVar, new uxf("TITLE", 1), new uxf("UPDATED_AT", 2)};
        t = uxfVarArr;
        u = new ws4(uxfVarArr);
    }

    public static uxf valueOf(String str) {
        return (uxf) Enum.valueOf(uxf.class, str);
    }

    public static uxf[] values() {
        return (uxf[]) t.clone();
    }
}
