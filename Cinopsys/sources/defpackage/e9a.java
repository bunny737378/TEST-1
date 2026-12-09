package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class e9a {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;
    public final Object e;

    public e9a(HttpURLConnection httpURLConnection) {
        this.a = -1L;
        this.e = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    public final void a(String str, String str2) {
        ((HttpURLConnection) this.e).addRequestProperty(str, str2);
    }

    public final pq0 b() throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.e;
        if (((tbg) this.d) != null) {
            String str = (String) this.c;
            if (str != null) {
                a("Content-Type", str);
            }
            String str2 = (String) this.b;
            if (str2 != null) {
                a("Content-Encoding", str2);
            }
            long j = this.a;
            if (j >= 0) {
                httpURLConnection.setRequestProperty("Content-Length", Long.toString(j));
            }
            String requestMethod = httpURLConnection.getRequestMethod();
            if ("POST".equals(requestMethod) || "PUT".equals(requestMethod)) {
                httpURLConnection.setDoOutput(true);
                if (j < 0 || j > 2147483647L) {
                    httpURLConnection.setChunkedStreamingMode(0);
                } else {
                    httpURLConnection.setFixedLengthStreamingMode((int) j);
                }
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    try {
                        ((tbg) this.d).b(outputStream);
                        outputStream.close();
                    } catch (IOException e) {
                        try {
                            if (httpURLConnection.getResponseCode() > 0) {
                                try {
                                    outputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                        } catch (IOException unused2) {
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        outputStream.close();
                    } catch (IOException unused3) {
                    }
                    throw th;
                }
            } else {
                qgl.r(j == 0, "%s with non-zero content length is not supported", requestMethod);
            }
        } else if ("DELETE".equals(httpURLConnection.getRequestMethod())) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setFixedLengthStreamingMode(0L);
        }
        try {
            httpURLConnection.connect();
            return new pq0(httpURLConnection);
        } catch (Throwable th2) {
            httpURLConnection.disconnect();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:14:0x005c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ac A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0049, please report this as an issue */
    public final boolean c(long j, n6l n6lVar) {
        long jC;
        k7l k7lVar;
        sbl sblVar = (sbl) this.e;
        if (((ArrayList) this.d) == null) {
            this.d = new ArrayList();
        }
        if (((ArrayList) this.c) == null) {
            this.c = new ArrayList();
        }
        if (((ArrayList) this.d).isEmpty()) {
            jC = this.a + ((long) n6lVar.c(null));
            if (((ArrayList) this.d).isEmpty()) {
                this.a = jC;
                ((ArrayList) this.d).add(n6lVar);
                ((ArrayList) this.c).add(Long.valueOf(j));
                k7lVar = (k7l) this.b;
                if (((ArrayList) this.d).size() >= Math.max(1, sblVar.g0().h0(k7lVar != null ? k7lVar.t() : null, z0l.k))) {
                    return true;
                }
            } else {
                sblVar.g0();
                if (jC < Math.max(0, ((Integer) z0l.j.a(null)).intValue())) {
                    this.a = jC;
                    ((ArrayList) this.d).add(n6lVar);
                    ((ArrayList) this.c).add(Long.valueOf(j));
                    k7lVar = (k7l) this.b;
                    if (((ArrayList) this.d).size() >= Math.max(1, sblVar.g0().h0(k7lVar != null ? k7lVar.t() : null, z0l.k))) {
                        return true;
                    }
                }
            }
        } else {
            if (((((n6l) ((ArrayList) this.d).get(0)).A() / 1000) / 60) / 60 == ((n6lVar.A() / 1000) / 60) / 60) {
                jC = this.a + ((long) n6lVar.c(null));
                if (((ArrayList) this.d).isEmpty()) {
                    sblVar.g0();
                    if (jC < Math.max(0, ((Integer) z0l.j.a(null)).intValue())) {
                        this.a = jC;
                        ((ArrayList) this.d).add(n6lVar);
                        ((ArrayList) this.c).add(Long.valueOf(j));
                        k7lVar = (k7l) this.b;
                        if (((ArrayList) this.d).size() >= Math.max(1, sblVar.g0().h0(k7lVar != null ? k7lVar.t() : null, z0l.k))) {
                            return true;
                        }
                    }
                } else {
                    this.a = jC;
                    ((ArrayList) this.d).add(n6lVar);
                    ((ArrayList) this.c).add(Long.valueOf(j));
                    k7lVar = (k7l) this.b;
                    if (((ArrayList) this.d).size() >= Math.max(1, sblVar.g0().h0(k7lVar != null ? k7lVar.t() : null, z0l.k))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public e9a(sbl sblVar) {
        this.e = sblVar;
    }
}
