package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tp6 {
    public final String a;
    public int b;

    public tp6(int i, String str) {
        this.b = i;
        this.a = str;
    }

    public final boolean a() {
        return this.b >= this.a.length();
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final void d() throws o4b {
        if (e(')')) {
            return;
        }
        h("expected )");
        throw null;
    }

    public final boolean e(char c) {
        int i = this.b;
        String str = this.a;
        return i < str.length() && str.charAt(this.b) == c;
    }

    public final int f(String str) throws o4b {
        Integer numG0 = edg.G0(10, g(str));
        if (numG0 != null) {
            return numG0.intValue();
        }
        h("expected int");
        throw null;
    }

    public final String g(String str) {
        String str2;
        int i = this.b;
        while (true) {
            int i2 = this.b;
            str2 = this.a;
            if (i2 >= str2.length() || xcg.L0(str, str2.charAt(this.b))) {
                break;
            }
            this.b++;
        }
        int i3 = this.b;
        return i3 > i ? str2.substring(i, i3) : "";
    }

    public final void h(String str) throws o4b {
        int i = this.b;
        String str2 = this.a;
        int iMin = Math.min(i, str2.length());
        String strSubstring = str2.substring(0, iMin);
        String strSubstring2 = str2.substring(iMin);
        StringBuilder sbT = tb2.t("Error while parsing source information: ", str, " at ", strSubstring, "|");
        sbT.append(strSubstring2);
        throw new o4b(sbT.toString());
    }

    public tp6(String str) {
        this.a = str;
    }
}
