package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class at3 extends RuntimeException {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at3(byte b) {
        super("Context cannot be null");
        this.q = b;
        switch (b) {
            case 9:
                break;
            case 10:
            default:
                break;
            case 11:
                super("Failed to bind to the service.");
                break;
        }
    }

    public static at3 a(int i, int i2, String str, String str2) {
        return new at3(e(i, i2, str, str2), (byte) 10);
    }

    public static at3 b(int i, String str, String str2) {
        return new at3(e(i, i + 1, str, str2), (byte) 10);
    }

    public static at3 c(int i, String str, String str2) {
        return new at3(e(i, -1, str, str2), (byte) 10);
    }

    public static at3 d(String str) {
        return new at3(str, (byte) 10);
    }

    public static String e(int i, int i2, String str, String str2) {
        if (i2 < 0) {
            i2 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i - 5, i);
        } else {
            sb.append((CharSequence) str2, 0, i);
        }
        sb.append('[');
        sb.append(str2.substring(i, i2));
        sb.append(']');
        if (str2.length() - i2 > 8) {
            sb.append((CharSequence) str2, i2, i2 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i2, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        switch (this.q) {
            case 10:
                synchronized (this) {
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at3(String str, Throwable th, byte b) {
        super(str, th);
        this.q = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at3(String str, boolean z) {
        super(str);
        this.q = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at3(Throwable th, byte b) {
        super(th);
        this.q = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at3(String str, byte b) {
        super(str);
        this.q = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at3(maa maaVar) {
        super(bjb.C(maaVar.a, "HTTP "));
        this.q = (byte) 3;
    }
}
