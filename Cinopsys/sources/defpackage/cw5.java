package defpackage;

import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cw5 extends yv5 {
    public static final lbb B = new lbb("=&-_.!~*'()@:$,;/?:", false);
    public final String A;
    public final String v;
    public final String w;
    public final String x;
    public final int y;
    public ArrayList z;

    public cw5(URL url) {
        ArrayList arrayList;
        String protocol = url.getProtocol();
        String host = url.getHost();
        int port = url.getPort();
        String path = url.getPath();
        String ref = url.getRef();
        String query = url.getQuery();
        String userInfo = url.getUserInfo();
        this.y = -1;
        this.v = protocol.toLowerCase(Locale.US);
        this.w = host;
        this.y = port;
        if (path == null || path.length() == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            boolean z = true;
            int i = 0;
            while (z) {
                int iIndexOf = path.indexOf(47, i);
                boolean z2 = iIndexOf != -1;
                String strSubstring = z2 ? path.substring(i, iIndexOf) : path.substring(i);
                lbb lbbVar = w42.a;
                try {
                    arrayList.add(URLDecoder.decode(strSubstring.replace("+", "%2B"), StandardCharsets.UTF_8.name()));
                    i = iIndexOf + 1;
                    z = z2;
                } catch (UnsupportedEncodingException e) {
                    w46.n(e);
                }
            }
        }
        this.z = arrayList;
        this.A = ref != null ? w42.a(ref) : null;
        if (query != null) {
            String str = ssi.a;
            try {
                ssi.a(new StringReader(query), this, true);
            } catch (IOException e2) {
                j8h.a(e2);
                throw null;
            }
        }
        this.x = userInfo != null ? w42.a(userInfo) : null;
    }

    public static void d(Set set, StringBuilder sb) {
        Iterator it = set.iterator();
        boolean zF = true;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            if (value != null) {
                String strC = w42.f.c((String) entry.getKey());
                if (value instanceof Collection) {
                    Iterator it2 = ((Collection) value).iterator();
                    while (it2.hasNext()) {
                        zF = f(zF, sb, strC, it2.next());
                    }
                } else {
                    zF = f(zF, sb, strC, value);
                }
            }
        }
    }

    public static boolean f(boolean z, StringBuilder sb, String str, Object obj) {
        if (z) {
            sb.append('?');
            z = false;
        } else {
            sb.append('&');
        }
        sb.append(str);
        String strC = w42.f.c(obj.toString());
        if (strC.length() != 0) {
            sb.append('=');
            sb.append(strC);
        }
        return z;
    }

    @Override // defpackage.yv5, java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj) && (obj instanceof cw5)) {
            return h().equals(((cw5) obj).h());
        }
        return false;
    }

    public final void g(StringBuilder sb) {
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            String str = (String) this.z.get(i);
            if (i != 0) {
                sb.append('/');
            }
            if (str.length() != 0) {
                sb.append(w42.c.c(str));
            }
        }
    }

    public final String h() {
        String str = this.v;
        str.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append("://");
        String str2 = this.x;
        if (str2 != null) {
            sb.append(w42.e.c(str2));
            sb.append('@');
        }
        String str3 = this.w;
        str3.getClass();
        sb.append(str3);
        int i = this.y;
        if (i != -1) {
            sb.append(':');
            sb.append(i);
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        if (this.z != null) {
            g(sb2);
        }
        d(new wv5(this), sb2);
        String str4 = this.A;
        if (str4 != null) {
            sb2.append('#');
            sb2.append(B.c(str4));
        }
        return string.concat(sb2.toString());
    }

    @Override // defpackage.yv5, java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return h().hashCode();
    }

    @Override // defpackage.yv5, java.util.AbstractMap
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final cw5 clone() {
        cw5 cw5Var = (cw5) super.clone();
        if (this.z != null) {
            cw5Var.z = new ArrayList(this.z);
        }
        return cw5Var;
    }

    @Override // defpackage.yv5, java.util.AbstractMap
    public final String toString() {
        return h();
    }

    public cw5(String str) {
        try {
            this(new URL(str));
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
