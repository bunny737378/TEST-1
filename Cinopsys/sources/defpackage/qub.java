package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class qub {
    public static final qub q;
    public static final /* synthetic */ qub[] t;
    public static final /* synthetic */ ws4 u;

    static {
        qub qubVar = new qub("BEST", 0);
        q = qubVar;
        qub[] qubVarArr = {qubVar, new qub("LAST_WATCHED", 1), new qub("LAST_WATCHLISTED", 2), new qub("LAST_RATED", 3), new qub("RANDOM_WATCHED", 4)};
        t = qubVarArr;
        u = new ws4(qubVarArr);
    }

    public static ws4 a() {
        return u;
    }

    public static qub valueOf(String str) {
        return (qub) Enum.valueOf(qub.class, str);
    }

    public static qub[] values() {
        return (qub[]) t.clone();
    }
}
