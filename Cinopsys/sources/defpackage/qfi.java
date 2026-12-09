package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class qfi {
    public static final qfi q;
    public static final qfi t;
    public static final /* synthetic */ qfi[] u;

    static {
        qfi qfiVar = new qfi("DEFERRED", 0);
        q = qfiVar;
        qfi qfiVar2 = new qfi("IMMEDIATE", 1);
        t = qfiVar2;
        u = new qfi[]{qfiVar, qfiVar2, new qfi("EXCLUSIVE", 2)};
    }

    public static qfi valueOf(String str) {
        return (qfi) Enum.valueOf(qfi.class, str);
    }

    public static qfi[] values() {
        return (qfi[]) u.clone();
    }
}
