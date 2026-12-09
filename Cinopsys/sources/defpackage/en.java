package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class en {
    public static final en q;
    public static final /* synthetic */ en[] t;

    /* JADX INFO: Fake field, exist only in values array */
    en EF0;

    static {
        en enVar = new en("AM", 0);
        en enVar2 = new en("PM", 1);
        q = enVar2;
        t = new en[]{enVar, enVar2};
    }

    public static en valueOf(String str) {
        return (en) Enum.valueOf(en.class, str);
    }

    public static en[] values() {
        return (en[]) t.clone();
    }
}
