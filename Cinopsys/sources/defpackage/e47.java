package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class e47 {
    public static final pv f = pv.d();
    public final HttpURLConnection a;
    public final kaa b;
    public long c = -1;
    public long d = -1;
    public final qbh e;

    public e47(HttpURLConnection httpURLConnection, qbh qbhVar, kaa kaaVar) {
        this.a = httpURLConnection;
        this.b = kaaVar;
        this.e = qbhVar;
        kaaVar.j(httpURLConnection.getURL().toString());
    }

    public final void a() throws IOException {
        long j = this.c;
        kaa kaaVar = this.b;
        qbh qbhVar = this.e;
        if (j == -1) {
            qbhVar.d();
            long j2 = qbhVar.q;
            this.c = j2;
            kaaVar.f(j2);
        }
        try {
            this.a.connect();
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final Object b() throws IOException {
        qbh qbhVar = this.e;
        i();
        HttpURLConnection httpURLConnection = this.a;
        int responseCode = httpURLConnection.getResponseCode();
        kaa kaaVar = this.b;
        kaaVar.d(responseCode);
        try {
            Object content = httpURLConnection.getContent();
            if (content instanceof InputStream) {
                kaaVar.g(httpURLConnection.getContentType());
                return new a47((InputStream) content, kaaVar, qbhVar);
            }
            kaaVar.g(httpURLConnection.getContentType());
            kaaVar.h(httpURLConnection.getContentLength());
            kaaVar.i(qbhVar.b());
            kaaVar.b();
            return content;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final Object c(Class[] clsArr) throws IOException {
        qbh qbhVar = this.e;
        i();
        HttpURLConnection httpURLConnection = this.a;
        int responseCode = httpURLConnection.getResponseCode();
        kaa kaaVar = this.b;
        kaaVar.d(responseCode);
        try {
            Object content = httpURLConnection.getContent(clsArr);
            if (content instanceof InputStream) {
                kaaVar.g(httpURLConnection.getContentType());
                return new a47((InputStream) content, kaaVar, qbhVar);
            }
            kaaVar.g(httpURLConnection.getContentType());
            kaaVar.h(httpURLConnection.getContentLength());
            kaaVar.i(qbhVar.b());
            kaaVar.b();
            return content;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final InputStream d() {
        HttpURLConnection httpURLConnection = this.a;
        kaa kaaVar = this.b;
        i();
        try {
            kaaVar.d(httpURLConnection.getResponseCode());
        } catch (IOException unused) {
            f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = httpURLConnection.getErrorStream();
        return errorStream != null ? new a47(errorStream, kaaVar, this.e) : errorStream;
    }

    public final InputStream e() throws IOException {
        qbh qbhVar = this.e;
        i();
        HttpURLConnection httpURLConnection = this.a;
        int responseCode = httpURLConnection.getResponseCode();
        kaa kaaVar = this.b;
        kaaVar.d(responseCode);
        kaaVar.g(httpURLConnection.getContentType());
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            return inputStream != null ? new a47(inputStream, kaaVar, qbhVar) : inputStream;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final boolean equals(Object obj) {
        return this.a.equals(obj);
    }

    public final OutputStream f() throws IOException {
        qbh qbhVar = this.e;
        kaa kaaVar = this.b;
        try {
            OutputStream outputStream = this.a.getOutputStream();
            return outputStream != null ? new b47(outputStream, kaaVar, qbhVar) : outputStream;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final int g() throws IOException {
        i();
        long j = this.d;
        qbh qbhVar = this.e;
        kaa kaaVar = this.b;
        if (j == -1) {
            long jB = qbhVar.b();
            this.d = jB;
            gaa gaaVar = kaaVar.v;
            gaaVar.j();
            ((jaa) gaaVar.t).W(jB);
        }
        try {
            int responseCode = this.a.getResponseCode();
            kaaVar.d(responseCode);
            return responseCode;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final String h() throws IOException {
        HttpURLConnection httpURLConnection = this.a;
        i();
        long j = this.d;
        qbh qbhVar = this.e;
        kaa kaaVar = this.b;
        if (j == -1) {
            long jB = qbhVar.b();
            this.d = jB;
            gaa gaaVar = kaaVar.v;
            gaaVar.j();
            ((jaa) gaaVar.t).W(jB);
        }
        try {
            String responseMessage = httpURLConnection.getResponseMessage();
            kaaVar.d(httpURLConnection.getResponseCode());
            return responseMessage;
        } catch (IOException e) {
            cg5.y(qbhVar, kaaVar, kaaVar);
            throw e;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i() {
        long j = this.c;
        kaa kaaVar = this.b;
        if (j == -1) {
            qbh qbhVar = this.e;
            qbhVar.d();
            long j2 = qbhVar.q;
            this.c = j2;
            kaaVar.f(j2);
        }
        HttpURLConnection httpURLConnection = this.a;
        String requestMethod = httpURLConnection.getRequestMethod();
        if (requestMethod != null) {
            kaaVar.c(requestMethod);
        } else if (httpURLConnection.getDoOutput()) {
            kaaVar.c("POST");
        } else {
            kaaVar.c("GET");
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
