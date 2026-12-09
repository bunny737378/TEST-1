package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class wp6 {
    public FilterInputStream a;
    public final String b;
    public final String c;
    public final oo6 d;
    public final pq0 e;
    public final int f;
    public final String g;
    public final hp6 h;
    public final short i;
    public final boolean j;
    public boolean k;

    public wp6(hp6 hp6Var, pq0 pq0Var) {
        StringBuilder sbH;
        this.h = hp6Var;
        fo6 fo6Var = hp6Var.c;
        this.i = hp6Var.e;
        boolean z = hp6Var.f;
        this.j = z;
        this.e = pq0Var;
        HttpURLConnection httpURLConnection = (HttpURLConnection) pq0Var.u;
        ArrayList arrayList = (ArrayList) pq0Var.v;
        this.b = httpURLConnection.getContentEncoding();
        int i = pq0Var.q;
        i = i < 0 ? 0 : i;
        this.f = i;
        String str = (String) pq0Var.t;
        this.g = str;
        Logger logger = yq6.a;
        boolean z2 = z && logger.isLoggable(Level.CONFIG);
        oo6 oo6Var = null;
        if (z2) {
            sbH = q8k.h("-------------- RESPONSE --------------");
            String str2 = rcg.a;
            sbH.append(str2);
            String headerField = httpURLConnection.getHeaderField(0);
            headerField = (headerField == null || !headerField.startsWith("HTTP/1.")) ? null : headerField;
            if (headerField != null) {
                sbH.append(headerField);
            } else {
                sbH.append(i);
                if (str != null) {
                    sbH.append(' ');
                    sbH.append(str);
                }
            }
            sbH.append(str2);
        } else {
            sbH = null;
        }
        StringBuilder sb = z2 ? sbH : null;
        fo6Var.clear();
        gi giVar = new gi(fo6Var, sb);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fo6Var.m((String) arrayList.get(i2), (String) ((ArrayList) pq0Var.w).get(i2), giVar);
        }
        ((w1) giVar.a).s0();
        String headerField2 = httpURLConnection.getHeaderField("Content-Type");
        headerField2 = headerField2 == null ? fo6Var.g() : headerField2;
        this.c = headerField2;
        if (headerField2 != null) {
            try {
                oo6Var = new oo6(headerField2);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.d = oo6Var;
        if (z2) {
            logger.config(sbH.toString());
        }
    }

    public final void a() {
        g();
        ((HttpURLConnection) this.e.u).disconnect();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a A[Catch: all -> 0x0058, EOFException -> 0x005d, TryCatch #2 {EOFException -> 0x005d, all -> 0x0058, blocks: (B:6:0x000c, B:8:0x0010, B:10:0x0022, B:12:0x002a, B:13:0x003a, B:15:0x0040, B:17:0x0048, B:18:0x0050), top: B:27:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [f9a] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.FilterInputStream] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final InputStream b() throws IOException {
        if (!this.k) {
            ?? C = this.e.c();
            if (C != 0) {
                try {
                    String str = this.b;
                    ?? gZIPInputStream = C;
                    if (str != null) {
                        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
                        if ("gzip".equals(lowerCase)) {
                            gZIPInputStream = new GZIPInputStream(new l66(new s63(C)));
                        } else {
                            gZIPInputStream = C;
                            if ("x-gzip".equals(lowerCase)) {
                                gZIPInputStream = new GZIPInputStream(new l66(new s63(C)));
                            }
                        }
                    }
                    Logger logger = yq6.a;
                    C = gZIPInputStream;
                    if (this.j) {
                        C = gZIPInputStream;
                        if (logger.isLoggable(Level.CONFIG)) {
                            C = new kf8(gZIPInputStream, logger, this.i);
                        }
                    }
                    this.a = new BufferedInputStream(C);
                } catch (EOFException unused) {
                    C.close();
                } catch (Throwable th) {
                    C.close();
                    throw th;
                }
            }
            this.k = true;
        }
        return this.a;
    }

    public final Charset c() {
        oo6 oo6Var = this.d;
        if (oo6Var != null) {
            TreeMap treeMap = oo6Var.c;
            Locale locale = Locale.US;
            String str = (String) treeMap.get("charset".toLowerCase(locale));
            if ((str == null ? null : Charset.forName(str)) != null) {
                String str2 = (String) treeMap.get("charset".toLowerCase(locale));
                if (str2 == null) {
                    return null;
                }
                return Charset.forName(str2);
            }
            if ("application".equals(oo6Var.a) && "json".equals(oo6Var.b)) {
                return StandardCharsets.UTF_8;
            }
            if ("text".equals(oo6Var.a) && "csv".equals(oo6Var.b)) {
                return StandardCharsets.UTF_8;
            }
        }
        return StandardCharsets.ISO_8859_1;
    }

    public final hp6 d() {
        return this.h;
    }

    public final int e() {
        return this.f;
    }

    public final String f() {
        return this.g;
    }

    public final void g() {
        f9a f9aVarC;
        pq0 pq0Var = this.e;
        if (pq0Var == null || (f9aVarC = pq0Var.c()) == null) {
            return;
        }
        f9aVarC.close();
    }

    public final String h() throws IOException {
        InputStream inputStreamB = b();
        if (inputStreamB == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zr4.A(inputStreamB, byteArrayOutputStream, true);
        return byteArrayOutputStream.toString(c().name());
    }
}
