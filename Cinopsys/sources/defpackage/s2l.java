package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class s2l implements Runnable {
    public final /* synthetic */ byte q = 1;
    public final URL t;
    public final byte[] u;
    public final String v;
    public final Object w;
    public final Map x;
    public final /* synthetic */ znk y;

    public s2l(u2l u2lVar, String str, URL url, byte[] bArr, Map map, o2l o2lVar) {
        Objects.requireNonNull(u2lVar);
        this.y = u2lVar;
        ual.m(str);
        ual.p(url);
        this.t = url;
        this.u = bArr;
        this.w = o2lVar;
        this.v = str;
        this.x = map;
    }

    public final void a(int i, IOException iOException, byte[] bArr, Map map) {
        n0l n0lVar = ((f4l) ((d9l) this.y).q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new a9l(this, i, iOException, bArr, map));
    }

    /* JADX WARN: Code duplicated, block: B:154:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:175:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0154  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        int responseCode;
        HttpURLConnection httpURLConnection;
        IOException iOException;
        Map map;
        f2l f2lVar;
        n0l n0lVar;
        InputStream inputStream;
        Throwable th2;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection2;
        Map<String, List<String>> map2;
        IOException iOException2;
        OutputStream outputStream2;
        Map<String, List<String>> headerFields;
        InputStream inputStream2;
        byte[] bArr;
        byte b = this.q;
        byte[] bArr2 = this.u;
        Map map3 = this.x;
        URL url = this.t;
        znk znkVar = this.y;
        int responseCode2 = 0;
        String str = this.v;
        switch (b) {
            case 0:
                OutputStream outputStream3 = null;
                Map map4 = null;
                outputStream = null;
                outputStream3 = null;
                outputStream = null;
                outputStream3 = null;
                OutputStream outputStream4 = null;
                o2l o2lVar = (o2l) this.w;
                u2l u2lVar = (u2l) znkVar;
                f4l f4lVar = (f4l) u2lVar.q;
                f4l f4lVar2 = (f4l) u2lVar.q;
                n0l n0lVar2 = f4lVar.y;
                f4l.m(n0lVar2);
                n0lVar2.e0();
                try {
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDefaultUseCaches(false);
                    zrk zrkVar = f4lVar2.v;
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    if (map3 != null) {
                        try {
                            for (Map.Entry entry : map3.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        } catch (IOException e) {
                            iOException = e;
                            responseCode = 0;
                            map = null;
                            if (outputStream4 != null) {
                                try {
                                    outputStream4.close();
                                } catch (IOException e2) {
                                    k2l k2lVar = f4lVar2.x;
                                    f4l.m(k2lVar);
                                    k2lVar.x.c(k2l.d0(str), e2, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            n0lVar = f4lVar2.y;
                            f4l.m(n0lVar);
                            f2lVar = new f2l(this.v, o2lVar, responseCode, iOException, (byte[]) null, map);
                            n0lVar.j0(f2lVar);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            responseCode = 0;
                            th = th;
                            if (outputStream3 != null) {
                                try {
                                    outputStream3.close();
                                } catch (IOException e3) {
                                    k2l k2lVar2 = f4lVar2.x;
                                    f4l.m(k2lVar2);
                                    k2lVar2.x.c(k2l.d0(str), e3, "Error closing HTTP compressed POST connection output stream. appId");
                                }
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            n0l n0lVar3 = f4lVar2.y;
                            f4l.m(n0lVar3);
                            n0lVar3.j0(new f2l(this.v, o2lVar, responseCode, (IOException) null, (byte[]) null, map4));
                            throw th;
                        }
                    }
                    if (bArr2 != null) {
                        ybl yblVar = u2lVar.t.y;
                        sbl.W(yblVar);
                        byte[] bArrK0 = yblVar.K0(bArr2);
                        k2l k2lVar3 = f4lVar2.x;
                        f4l.m(k2lVar3);
                        h2l h2lVar = k2lVar3.F;
                        int length = bArrK0.length;
                        h2lVar.b("Uploading data. size", Integer.valueOf(length));
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                        httpURLConnection.setFixedLengthStreamingMode(length);
                        httpURLConnection.connect();
                        OutputStream outputStream5 = httpURLConnection.getOutputStream();
                        try {
                            outputStream5.write(bArrK0);
                            outputStream5.close();
                        } catch (IOException e4) {
                            iOException = e4;
                            responseCode = 0;
                            map = null;
                            outputStream4 = outputStream5;
                            if (outputStream4 != null) {
                                outputStream4.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            n0lVar = f4lVar2.y;
                            f4l.m(n0lVar);
                            f2lVar = new f2l(this.v, o2lVar, responseCode, iOException, (byte[]) null, map);
                            n0lVar.j0(f2lVar);
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            responseCode = 0;
                            outputStream3 = outputStream5;
                            httpURLConnection = httpURLConnection;
                            th = th;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            n0l n0lVar4 = f4lVar2.y;
                            f4l.m(n0lVar4);
                            n0lVar4.j0(new f2l(this.v, o2lVar, responseCode, (IOException) null, (byte[]) null, map4));
                            throw th;
                        }
                    }
                    responseCode = httpURLConnection.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields2 = httpURLConnection.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr3 = new byte[1024];
                                    while (true) {
                                        int i = inputStream.read(bArr3);
                                        if (i <= 0) {
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            inputStream.close();
                                            httpURLConnection.disconnect();
                                            n0lVar = f4lVar2.y;
                                            f4l.m(n0lVar);
                                            f2lVar = new f2l(this.v, o2lVar, responseCode, (IOException) null, byteArray, headerFields2);
                                            n0lVar.j0(f2lVar);
                                            return;
                                        }
                                        byteArrayOutputStream.write(bArr3, 0, i);
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                inputStream = null;
                            }
                        } catch (IOException e5) {
                            iOException = e5;
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            n0lVar = f4lVar2.y;
                            f4l.m(n0lVar);
                            f2lVar = new f2l(this.v, o2lVar, responseCode, iOException, (byte[]) null, map);
                            break;
                        } catch (Throwable th7) {
                            th = th7;
                            httpURLConnection = httpURLConnection;
                            th = th;
                            if (outputStream3 != null) {
                                outputStream3.close();
                                break;
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            n0l n0lVar5 = f4lVar2.y;
                            f4l.m(n0lVar5);
                            n0lVar5.j0(new f2l(this.v, o2lVar, responseCode, (IOException) null, (byte[]) null, map4));
                            throw th;
                        }
                    } catch (IOException e6) {
                        iOException = e6;
                        map = null;
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n0lVar = f4lVar2.y;
                        f4l.m(n0lVar);
                        f2lVar = new f2l(this.v, o2lVar, responseCode, iOException, (byte[]) null, map);
                        break;
                    } catch (Throwable th8) {
                        th = th8;
                        th = th;
                        if (outputStream3 != null) {
                            outputStream3.close();
                            break;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        n0l n0lVar6 = f4lVar2.y;
                        f4l.m(n0lVar6);
                        n0lVar6.j0(new f2l(this.v, o2lVar, responseCode, (IOException) null, (byte[]) null, map4));
                        throw th;
                    }
                } catch (IOException e7) {
                    iOException = e7;
                    responseCode = 0;
                    httpURLConnection = null;
                    map = null;
                } catch (Throwable th9) {
                    th = th9;
                    responseCode = 0;
                    httpURLConnection = null;
                    map4 = null;
                }
                break;
            default:
                d9l d9lVar = (d9l) znkVar;
                f4l f4lVar3 = (f4l) d9lVar.q;
                f4l f4lVar4 = (f4l) d9lVar.q;
                n0l n0lVar7 = f4lVar3.y;
                f4l.m(n0lVar7);
                n0lVar7.e0();
                try {
                    URLConnection uRLConnectionOpenConnection2 = url.openConnection();
                    if (!(uRLConnectionOpenConnection2 instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection2;
                    httpURLConnection2.setDefaultUseCaches(false);
                    zrk zrkVar2 = f4lVar4.v;
                    httpURLConnection2.setConnectTimeout(60000);
                    httpURLConnection2.setReadTimeout(61000);
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setDoInput(true);
                    try {
                        try {
                            HashMap map5 = (HashMap) map3;
                            if (map5 != null) {
                                for (Map.Entry entry2 : map5.entrySet()) {
                                    httpURLConnection2.addRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
                                }
                            }
                            if (bArr2 != null) {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                                    gZIPOutputStream.write(bArr2);
                                    gZIPOutputStream.close();
                                    byteArrayOutputStream2.close();
                                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                    k2l k2lVar4 = f4lVar4.x;
                                    f4l.m(k2lVar4);
                                    h2l h2lVar2 = k2lVar4.F;
                                    int length2 = byteArray2.length;
                                    h2lVar2.b("Uploading data. size", Integer.valueOf(length2));
                                    httpURLConnection2.setDoOutput(true);
                                    httpURLConnection2.addRequestProperty("Content-Encoding", "gzip");
                                    httpURLConnection2.setFixedLengthStreamingMode(length2);
                                    httpURLConnection2.connect();
                                    outputStream = httpURLConnection2.getOutputStream();
                                    try {
                                        outputStream.write(byteArray2);
                                        outputStream.close();
                                    } catch (IOException e8) {
                                        iOException2 = e8;
                                        outputStream2 = outputStream;
                                        httpURLConnection2 = httpURLConnection2;
                                        headerFields = null;
                                        if (outputStream2 != null) {
                                            try {
                                                outputStream2.close();
                                            } catch (IOException e9) {
                                                k2l k2lVar5 = f4lVar4.x;
                                                f4l.m(k2lVar5);
                                                k2lVar5.x.c(k2l.d0(str), e9, "Error closing HTTP compressed POST connection output stream. appId");
                                            }
                                            break;
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        a(responseCode2, iOException2, null, headerFields);
                                        return;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        httpURLConnection2 = httpURLConnection2;
                                        map2 = null;
                                        th2 = th;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException e10) {
                                                k2l k2lVar6 = f4lVar4.x;
                                                f4l.m(k2lVar6);
                                                k2lVar6.x.c(k2l.d0(str), e10, "Error closing HTTP compressed POST connection output stream. appId");
                                            }
                                            break;
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        a(responseCode2, null, null, map2);
                                        throw th2;
                                    }
                                } catch (IOException e11) {
                                    k2l k2lVar7 = f4lVar4.x;
                                    f4l.m(k2lVar7);
                                    k2lVar7.x.b("Failed to gzip post request content", e11);
                                    throw e11;
                                }
                            }
                            responseCode2 = httpURLConnection2.getResponseCode();
                            try {
                                headerFields = httpURLConnection2.getHeaderFields();
                                try {
                                    if (responseCode2 == 204) {
                                        bArr = d9l.u;
                                        responseCode2 = 204;
                                    } else {
                                        try {
                                            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                            inputStream2 = httpURLConnection2.getInputStream();
                                            try {
                                                byte[] bArr4 = new byte[1024];
                                                while (true) {
                                                    int i2 = inputStream2.read(bArr4);
                                                    if (i2 > 0) {
                                                        byteArrayOutputStream3.write(bArr4, 0, i2);
                                                    } else {
                                                        byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                                                        inputStream2.close();
                                                        bArr = byteArray3;
                                                    }
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                if (inputStream2 != null) {
                                                    inputStream2.close();
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            inputStream2 = null;
                                        }
                                    }
                                    httpURLConnection2.disconnect();
                                    a(responseCode2, null, bArr, headerFields);
                                    return;
                                } catch (IOException e12) {
                                    e = e12;
                                    iOException2 = e;
                                    outputStream2 = null;
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                        break;
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    a(responseCode2, iOException2, null, headerFields);
                                    return;
                                } catch (Throwable th13) {
                                    th = th13;
                                    responseCode2 = responseCode2;
                                    map2 = headerFields;
                                    outputStream = null;
                                    httpURLConnection2 = httpURLConnection2;
                                    th2 = th;
                                    if (outputStream != null) {
                                        outputStream.close();
                                        break;
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    a(responseCode2, null, null, map2);
                                    throw th2;
                                }
                            } catch (IOException e13) {
                                e = e13;
                                headerFields = null;
                            } catch (Throwable th14) {
                                th = th14;
                                responseCode2 = responseCode2;
                                outputStream = null;
                                map2 = null;
                                th2 = th;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                a(responseCode2, null, null, map2);
                                throw th2;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                        }
                    } catch (IOException e14) {
                        e = e14;
                        headerFields = null;
                    }
                } catch (IOException e15) {
                    iOException2 = e15;
                    outputStream2 = null;
                    httpURLConnection2 = null;
                } catch (Throwable th16) {
                    th2 = th16;
                    outputStream = null;
                    httpURLConnection2 = null;
                    map2 = null;
                }
                break;
        }
    }

    public s2l(d9l d9lVar, String str, URL url, byte[] bArr, HashMap map, y8l y8lVar) {
        Objects.requireNonNull(d9lVar);
        this.y = d9lVar;
        ual.m(str);
        this.t = url;
        this.u = bArr;
        this.w = y8lVar;
        this.v = str;
        this.x = map;
    }
}
