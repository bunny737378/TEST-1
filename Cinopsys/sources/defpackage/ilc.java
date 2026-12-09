package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ilc extends p4 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ilc(jlc jlcVar, String str, byte b) {
        super(jlcVar, str);
        this.c = b;
    }

    public static int v(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('A' <= c && c < '[') {
            return c - '7';
        }
        if (c == ' ') {
            return 36;
        }
        if (c == ':') {
            return 44;
        }
        if (c == '$') {
            return 37;
        }
        if (c == '%') {
            return 38;
        }
        if (c == '*') {
            return 39;
        }
        if (c == '+') {
            return 40;
        }
        switch (c) {
            case '-':
                return 41;
            case '.':
                return 42;
            case '/':
                return 43;
            default:
                throw new IllegalArgumentException("Illegal character: " + c);
        }
    }

    @Override // defpackage.p4
    public final int n() {
        switch (this.c) {
            case 0:
                break;
        }
        return ((String) this.a).length();
    }

    @Override // defpackage.p4
    public final void u(ni1 ni1Var) {
        int i = 0;
        switch (this.c) {
            case 0:
                String str = (String) this.a;
                int length = str.length();
                while (true) {
                    int i2 = i + 1;
                    if (i2 < length) {
                        ni1Var.c(v(str.charAt(i2)) + (v(str.charAt(i)) * 45), 11);
                        i += 2;
                    } else if (i < length) {
                        ni1Var.c(v(str.charAt(i)), 6);
                    }
                    break;
                }
                break;
            default:
                String str2 = (String) this.a;
                int length2 = str2.length();
                while (true) {
                    int i3 = i + 2;
                    if (i3 < length2) {
                        int i4 = i + 3;
                        ni1Var.c(Integer.parseInt(str2.substring(i, i4)), 10);
                        i = i4;
                    } else if (i < length2) {
                        int i5 = length2 - i;
                        if (i5 == 1) {
                            ni1Var.c(Integer.parseInt(str2.substring(i, i + 1)), 4);
                        } else if (i5 == 2) {
                            ni1Var.c(Integer.parseInt(str2.substring(i, i3)), 7);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
