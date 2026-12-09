package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wl6 {
    public static final Map a = jk8.S(new k3b("amp", "&"), new k3b("lt", "<"), new k3b("gt", ">"), new k3b("quot", "\""), new k3b("apos", "'"), new k3b("nbsp", " "));
    public static final z1d b = new z1d("&(?:(amp|lt|gt|quot|apos|nbsp)|#(\\d+)|#[xX]([0-9a-fA-F]+));");
    public static final z1d c = new z1d("<br\\s*/?>", a2d.t);
    public static final z1d d = new z1d("<[^>]+>");
    public static final z1d e = new z1d("\n{3,}");

    public static final String a(String str) {
        str.getClass();
        String strG = d.g(c.g(str, "\n"), "");
        if (xcg.T0(strG, '&', 0, 6) >= 0) {
            strG = b.f(strG, new sp5((byte) 26));
        }
        return xcg.y1(e.g(edg.B0(edg.B0(strG, "\\'", "'", false), "\\\"", "\"", false), "\n\n")).toString();
    }

    public static final String b(int i, String str) {
        Integer numG0 = edg.G0(i, str);
        if (numG0 != null) {
            int iIntValue = numG0.intValue();
            if (iIntValue < 0 || iIntValue >= 1114112) {
                numG0 = null;
            }
            if (numG0 != null) {
                int iIntValue2 = numG0.intValue();
                if (iIntValue2 < 65536) {
                    return String.valueOf((char) iIntValue2);
                }
                int i2 = iIntValue2 - 65536;
                return new String(new char[]{(char) ((i2 >>> 10) + 55296), (char) ((i2 & 1023) + 56320)});
            }
        }
        return null;
    }
}
