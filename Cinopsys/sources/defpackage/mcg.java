package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mcg extends b2 {
    public final String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mcg(String str, oa7 oa7Var) {
        super(oa7Var);
        str.getClass();
        this.y = str;
    }

    @Override // defpackage.b2
    public final int A(int i) {
        if (i < this.y.length()) {
            return i;
        }
        return -1;
    }

    @Override // defpackage.b2
    public final int B() {
        char cCharAt;
        int i = this.t;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.y;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.t = i;
        return i;
    }

    @Override // defpackage.b2
    public final boolean d() {
        int i = this.t;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.y;
            if (i >= str.length()) {
                this.t = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.t = i;
                return b2.w(cCharAt);
            }
            i++;
        }
    }

    @Override // defpackage.b2
    public final String g() {
        l('\"');
        int i = this.t;
        String str = this.y;
        int iT0 = xcg.T0(str, '\"', i, 4);
        if (iT0 == -1) {
            p();
            int i2 = this.t;
            b2.t(this, lra.p("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        for (int i3 = i; i3 < iT0; i3++) {
            if (str.charAt(i3) == '\\') {
                return o(this.t, i3, str);
            }
        }
        this.t = iT0 + 1;
        return str.substring(i, iT0);
    }

    @Override // defpackage.b2
    public final byte h() {
        String str;
        int i = this.t;
        while (true) {
            str = this.y;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.t = i2;
                return ick.C(cCharAt);
            }
            i = i2;
        }
        this.t = str.length();
        return (byte) 10;
    }

    @Override // defpackage.b2
    public final void l(char c) {
        int i = this.t;
        if (i == -1) {
            E(c);
            throw null;
        }
        while (true) {
            String str = this.y;
            if (i >= str.length()) {
                this.t = -1;
                E(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.t = i2;
                if (cCharAt == c) {
                    return;
                }
                E(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.b2
    public final CharSequence v() {
        return this.y;
    }

    @Override // defpackage.b2
    public final String x(String str) {
        str.getClass();
        int i = this.t;
        try {
            if (h() == 6 && e77.i(z(), str)) {
                this.w = null;
                if (h() == 5) {
                    return z();
                }
            }
            return null;
        } finally {
            this.t = i;
            this.w = null;
        }
    }
}
