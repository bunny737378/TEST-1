package defpackage;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class br6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final String g;
    public final String h;

    public br6(String str, String str2, String str3, String str4, int i, ArrayList arrayList, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = str5;
        this.h = str6;
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(xcg.T0(str, ':', length, 4) + 1, xcg.T0(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iT0 = xcg.T0(str, '/', length, 4);
        return str.substring(iT0, mhk.e(iT0, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iT0 = xcg.T0(str, '/', length, 4);
        int iE = mhk.e(iT0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iT0 < iE) {
            int i = iT0 + 1;
            int iF = mhk.f(str, '/', i, iE);
            arrayList.add(str.substring(i, iF));
            iT0 = iF;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f == null) {
            return null;
        }
        String str = this.h;
        int iT0 = xcg.T0(str, '?', 0, 6) + 1;
        return str.substring(iT0, mhk.f(str, '#', iT0, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(length, mhk.e(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof br6) && ((br6) obj).h.equals(this.h);
    }

    public final boolean f() {
        return e77.i(this.a, "https");
    }

    public final ar6 g() {
        int i;
        ar6 ar6Var = new ar6();
        String str = this.a;
        ar6Var.a = str;
        ar6Var.b = e();
        ar6Var.c = a();
        ar6Var.d = this.d;
        str.getClass();
        if (str.equals("http")) {
            i = 80;
        } else {
            i = str.equals("https") ? 443 : -1;
        }
        int i2 = this.e;
        ar6Var.e = i2 != i ? i2 : -1;
        ArrayList arrayList = ar6Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        ar6Var.g = strD != null ? ar6.d(ual.i(0, 0, 83, strD, " \"'<>#")) : null;
        if (this.g != null) {
            String str2 = this.h;
            strSubstring = str2.substring(xcg.T0(str2, '#', 0, 6) + 1);
        }
        ar6Var.h = strSubstring;
        return ar6Var;
    }

    public final String h() {
        ar6 ar6Var;
        try {
            ar6Var = new ar6();
            ar6Var.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            ar6Var = null;
        }
        ar6Var.getClass();
        ar6Var.b = ual.i(0, 0, 123, "", " \"':;<=>@[]^`{}|/\\?#");
        ar6Var.c = ual.i(0, 0, 123, "", " \"':;<=>@[]^`{}|/\\?#");
        return ar6Var.a().h;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final URI i() {
        String strReplaceAll;
        ar6 ar6VarG = g();
        ArrayList arrayList = ar6VarG.f;
        String str = ar6VarG.d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        ar6VarG.d = strReplaceAll;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ual.i(0, 0, 99, (String) arrayList.get(i), "[]"));
        }
        ArrayList arrayList2 = ar6VarG.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? ual.i(0, 0, 67, str2, "\\^`{|}") : null);
            }
        }
        String str3 = ar6VarG.h;
        ar6VarG.h = str3 != null ? ual.i(0, 0, 35, str3, " \"#<>\\^`{|}") : null;
        String string = ar6VarG.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                w46.n(e);
                return null;
            }
        }
    }

    public final URL j() {
        try {
            return new URL(this.h);
        } catch (MalformedURLException e) {
            w46.n(e);
            return null;
        }
    }

    public final String toString() {
        return this.h;
    }
}
