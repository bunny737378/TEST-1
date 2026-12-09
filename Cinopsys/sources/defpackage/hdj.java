package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hdj {
    public static final z1d a;
    public static final z1d b;
    public static final z1d c;
    public static final z1d d;
    public static final z1d e;
    public static final z1d f;
    public static final z1d g;
    public static final z1d h;
    public static final z1d i;

    static {
        a2d a2dVar = a2d.u;
        a2d a2dVar2 = a2d.t;
        Set setF1 = ze0.f1(new a2d[]{a2dVar, a2dVar2});
        a = new z1d("<a\\s+[^>]*?href=\"([^\"]*)\"[^>]*>(.*?)</a>", setF1);
        b = new z1d("<(b|strong)>(.*?)</\\1>", setF1);
        c = new z1d("<(i|em)>(.*?)</\\1>", setF1);
        d = new z1d("<(s|strike|del)>(.*?)</\\1>", setF1);
        e = new z1d("<code>(.*?)</code>", setF1);
        f = new z1d("</?u>", a2dVar2);
        g = new z1d("<blockquote>(.*?)</blockquote>", setF1);
        h = new z1d("<br\\s*/?>", a2dVar2);
        i = new z1d("\n{3,}");
    }

    public static String a(String str) {
        str.getClass();
        if (!xcg.L0(str, '<') && !xcg.L0(str, '&')) {
            return str;
        }
        return xcg.y1(i.g(edg.B0(edg.B0(edg.B0(edg.B0(edg.B0(h.g(g.f(f.g(e.f(d.f(c.f(b.f(a.f(edg.B0(str, "\r\n", "\n", false), new ryi((byte) 12)), new ryi((byte) 13)), new ryi((byte) 14)), new ryi((byte) 15)), new ryi((byte) 16)), ""), new ryi((byte) 17)), "\n"), "&lt;", "<", false), "&gt;", ">", false), "&quot;", "\"", false), "&#39;", "'", false), "&amp;", "&", false), "\n\n")).toString();
    }

    public static String b(String str, String str2) {
        String strSubstring;
        String string = xcg.y1(str2).toString();
        if (string.length() == 0) {
            return str2;
        }
        int length = str2.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                strSubstring = str2;
                break;
            }
            if (!jn4.P(str2.charAt(i2))) {
                strSubstring = str2.substring(0, i2);
                break;
            }
            i2++;
        }
        int length2 = str2.length();
        do {
            length2--;
            if (-1 < length2) {
            }
            return bjb.q(strSubstring, str, string, str, str2);
        } while (jn4.P(str2.charAt(length2)));
        str2 = str2.substring(length2 + 1);
        return bjb.q(strSubstring, str, string, str, str2);
    }
}
