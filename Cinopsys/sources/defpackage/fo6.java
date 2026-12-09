package defpackage;

import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class fo6 extends yv5 {

    @md7("Accept")
    private List<String> accept;

    @md7("Accept-Encoding")
    private List<String> acceptEncoding;

    @md7("Age")
    private List<Long> age;

    @md7("WWW-Authenticate")
    private List<String> authenticate;

    @md7("Authorization")
    private List<String> authorization;

    @md7("Cache-Control")
    private List<String> cacheControl;

    @md7("Content-Encoding")
    private List<String> contentEncoding;

    @md7("Content-Length")
    private List<Long> contentLength;

    @md7("Content-MD5")
    private List<String> contentMD5;

    @md7("Content-Range")
    private List<String> contentRange;

    @md7("Content-Type")
    private List<String> contentType;

    @md7("Cookie")
    private List<String> cookie;

    @md7("Date")
    private List<String> date;

    @md7("ETag")
    private List<String> etag;

    @md7("Expires")
    private List<String> expires;

    @md7("If-Match")
    private List<String> ifMatch;

    @md7("If-Modified-Since")
    private List<String> ifModifiedSince;

    @md7("If-None-Match")
    private List<String> ifNoneMatch;

    @md7("If-Range")
    private List<String> ifRange;

    @md7("If-Unmodified-Since")
    private List<String> ifUnmodifiedSince;

    @md7("Last-Modified")
    private List<String> lastModified;

    @md7("Location")
    private List<String> location;

    @md7("MIME-Version")
    private List<String> mimeVersion;

    @md7("Range")
    private List<String> range;

    @md7("Retry-After")
    private List<String> retryAfter;

    @md7("User-Agent")
    private List<String> userAgent;

    @md7("Warning")
    private List<String> warning;

    public fo6() {
        super(EnumSet.of(xv5.q));
        this.acceptEncoding = new ArrayList(Collections.singleton("gzip"));
    }

    public static void d(Logger logger, StringBuilder sb, StringBuilder sb2, e9a e9aVar, String str, Object obj, OutputStreamWriter outputStreamWriter) {
        if (obj == null || mn3.c(obj)) {
            return;
        }
        String string = obj instanceof Enum ? pa5.b((Enum) obj).d : obj.toString();
        String str2 = (("Authorization".equalsIgnoreCase(str) || "Cookie".equalsIgnoreCase(str)) && (logger == null || !logger.isLoggable(Level.ALL))) ? "<Not Logged>" : string;
        if (sb != null) {
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append(rcg.a);
        }
        if (sb2 != null) {
            tb2.A(sb2, " -H '", str, ": ", str2);
            sb2.append("'");
        }
        if (e9aVar != null) {
            e9aVar.a(str, string);
        }
        if (outputStreamWriter != null) {
            outputStreamWriter.write(str);
            outputStreamWriter.write(": ");
            outputStreamWriter.write(string);
            outputStreamWriter.write("\r\n");
        }
    }

    public static ArrayList f(Object obj) {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        return arrayList;
    }

    @Override // defpackage.yv5
    /* JADX INFO: renamed from: a */
    public final yv5 clone() {
        return (fo6) super.clone();
    }

    @Override // defpackage.yv5, java.util.AbstractMap
    public final Object clone() {
        return (fo6) super.clone();
    }

    public final String g() {
        List<String> list = this.contentType;
        return list == null ? null : list.get(0);
    }

    public final String h() {
        List<String> list = this.location;
        return list == null ? null : list.get(0);
    }

    public final String j() {
        List<String> list = this.range;
        return list == null ? null : list.get(0);
    }

    public final String l() {
        List<String> list = this.userAgent;
        return list == null ? null : list.get(0);
    }

    public final void m(String str, String str2, gi giVar) {
        List list = (List) giVar.d;
        jg2 jg2Var = (jg2) giVar.c;
        w1 w1Var = (w1) giVar.a;
        StringBuilder sb = (StringBuilder) giVar.b;
        if (sb != null) {
            sb.append(str + ": " + str2);
            sb.append(rcg.a);
        }
        pa5 pa5VarA = jg2Var.a(str);
        if (pa5VarA == null) {
            ArrayList arrayList = (ArrayList) get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                super.c(str, arrayList);
            }
            arrayList.add(str2);
            return;
        }
        Field field = pa5VarA.b;
        Type typeJ = mn3.j(list, field.getGenericType());
        if (qsh.s(typeJ)) {
            Class clsM = qsh.m(list, qsh.k(typeJ));
            w1Var.n0(field, clsM, mn3.i(mn3.j(list, clsM), str2));
        } else {
            if (!qsh.u(qsh.m(list, typeJ), Iterable.class)) {
                pa5VarA.e(this, mn3.i(mn3.j(list, typeJ), str2));
                return;
            }
            Collection collectionF = (Collection) pa5.a(field, this);
            if (collectionF == null) {
                collectionF = mn3.f(typeJ);
                pa5VarA.e(this, collectionF);
            }
            collectionF.add(mn3.i(mn3.j(list, typeJ == Object.class ? null : qsh.j(typeJ, Iterable.class, 0)), str2));
        }
    }

    public final void n(String str, Object obj) {
        super.c(str, obj);
    }

    public final void o(String str) {
        this.authorization = f(str);
    }

    public final void p(String str) {
        this.contentRange = f(str);
    }

    public final void q() {
        this.ifMatch = null;
    }

    public final void r() {
        this.ifModifiedSince = null;
    }

    public final void s() {
        this.ifNoneMatch = null;
    }

    public final void t() {
        this.ifRange = null;
    }

    public final void u() {
        this.ifUnmodifiedSince = null;
    }

    public final void v(String str) {
        this.userAgent = f(str);
    }
}
