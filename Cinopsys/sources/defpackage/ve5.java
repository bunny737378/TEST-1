package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ve5 implements ue5 {
    public final String a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public ve5(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean a() {
        if (this.b != 0) {
            String strTrim = d().trim();
            if (a33.e.matcher(strTrim).matches()) {
                return true;
            }
            if (!a33.f.matcher(strTrim).matches()) {
                ds.i(lra.p("[Value: ", strTrim, "] cannot be converted to a boolean."));
                return false;
            }
        }
        return false;
    }

    public final double b() {
        if (this.b == 0) {
            return 0.0d;
        }
        String strTrim = d().trim();
        try {
            return Double.valueOf(strTrim).doubleValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(lra.p("[Value: ", strTrim, "] cannot be converted to a double."), e);
        }
    }

    public final long c() {
        if (this.b == 0) {
            return 0L;
        }
        String strTrim = d().trim();
        try {
            return Long.valueOf(strTrim).longValue();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(lra.p("[Value: ", strTrim, "] cannot be converted to a long."), e);
        }
    }

    public final String d() {
        return this.b == 0 ? "" : this.a;
    }
}
