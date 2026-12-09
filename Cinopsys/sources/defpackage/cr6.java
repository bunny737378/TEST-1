package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class cr6 implements tfi {
    public final HttpURLConnection a;
    public final pp3 b;
    public final eg3 c;
    public final byte[] d;
    public long e;
    public final int f;
    public c2i g;
    public int h = -1;
    public short i = 0;

    public cr6(HttpURLConnection httpURLConnection, String str, hz3 hz3Var, pp3 pp3Var, er4 er4Var, eg3 eg3Var) {
        this.a = httpURLConnection;
        try {
            httpURLConnection.setRequestMethod(str);
            httpURLConnection.setReadTimeout(300000);
            httpURLConnection.setConnectTimeout(300000);
            httpURLConnection.setDoInput(true);
            this.b = pp3Var;
            httpURLConnection.setDoOutput(true);
            if (pp3Var.getSize() >= 0) {
                long size = pp3Var.getSize() - pp3Var.c0();
                if (size < 2147483647L) {
                    httpURLConnection.setFixedLengthStreamingMode((int) size);
                } else {
                    httpURLConnection.setFixedLengthStreamingMode(size);
                }
            } else {
                httpURLConnection.setChunkedStreamingMode(0);
            }
            for (String str2 : Collections.unmodifiableSet(hz3Var.b.keySet())) {
                Iterator it = hz3Var.a(str2).iterator();
                while (it.hasNext()) {
                    httpURLConnection.addRequestProperty(str2, (String) it.next());
                }
            }
            this.f = 1;
            this.d = new byte[65536];
            this.c = eg3Var;
        } catch (ProtocolException e) {
            throw new IllegalArgumentException("Invalid http method.", e);
        }
    }

    @Override // defpackage.tfi
    public final g78 a() {
        j78 j78Var = new j78(new zw3(this, (byte) 1));
        eg3 eg3Var = this.c;
        if (eg3Var != null) {
            eg3Var.execute(j78Var);
            return j78Var;
        }
        Locale locale = Locale.ROOT;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new x7h(Executors.defaultThreadFactory(), "Scotty-Uploader-HttpUrlConnectionHttpClient-%d", new AtomicLong(0L)));
        executorServiceNewSingleThreadExecutor.execute(j78Var);
        executorServiceNewSingleThreadExecutor.shutdown();
        return j78Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tfi
    public final synchronized void b(c2i c2iVar, int i, int i2) {
        this.g = c2iVar;
        if (i > 0) {
            this.h = i;
        }
        if (i2 >= 0) {
            this.i = i2;
        }
    }

    @Override // defpackage.tfi
    public final long c() {
        return this.e;
    }

    public final synchronized void d() {
        int i;
        while (true) {
            i = this.f;
            if (i != 2) {
                break;
            } else {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        if (i == 3) {
            throw new ufi(2, "", null);
        }
        if (i != 1) {
            throw new at3((byte) 9);
        }
    }

    public final iv e() throws ufi {
        InputStream errorStream;
        HttpURLConnection httpURLConnection = this.a;
        d();
        try {
            int responseCode = httpURLConnection.getResponseCode();
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException unused) {
                errorStream = httpURLConnection.getErrorStream();
            }
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            hz3 hz3Var = null;
            if (headerFields != null) {
                hz3 hz3Var2 = new hz3((byte) 1);
                for (String str : headerFields.keySet()) {
                    if (str != null) {
                        for (String str2 : headerFields.get(str)) {
                            if (str.isEmpty()) {
                                vbd.q();
                                return null;
                            }
                            str2.getClass();
                            String lowerCase = str.toLowerCase(Locale.US);
                            HashMap map = hz3Var2.b;
                            if (!map.containsKey(lowerCase)) {
                                map.put(lowerCase, new ArrayList());
                            }
                            ((List) map.get(lowerCase)).add(str2);
                        }
                    }
                }
                hz3Var = hz3Var2;
            }
            iv ivVar = new iv();
            ivVar.a = responseCode;
            ivVar.b = hz3Var;
            ivVar.c = errorStream;
            return ivVar;
        } catch (IOException e) {
            throw new ufi(4, "Error while reading response code.", e);
        }
    }

    public final iv f() {
        boolean z;
        synchronized (this) {
        }
        d();
        try {
            OutputStream outputStream = this.a.getOutputStream();
            this.a.connect();
            if (this.b == null) {
                return e();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (true) {
                int i = 0;
                while (this.b.S()) {
                    try {
                        d();
                        int i2 = 0;
                        while (i2 < 65536) {
                            try {
                                if (!this.b.S()) {
                                    break;
                                }
                                try {
                                    int i3 = this.b.read(this.d, i2, 65536 - i2);
                                    this.e += (long) i3;
                                    i2 += i3;
                                    try {
                                        outputStream.write(this.d, i2 - i3, i3);
                                    } catch (IOException unused) {
                                        return e();
                                    }
                                } catch (IOException e) {
                                    throw new ufi(3, null, e);
                                }
                            } catch (IOException e2) {
                                throw new ufi(3, null, e2);
                            }
                        }
                        i += i2;
                        if (i >= this.h) {
                            if (this.i > 0) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                if (jCurrentTimeMillis2 - jCurrentTimeMillis >= this.i) {
                                    jCurrentTimeMillis = jCurrentTimeMillis2;
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                synchronized (this) {
                                    c2i c2iVar = this.g;
                                    if (c2iVar != null) {
                                        c2iVar.x(this);
                                    }
                                }
                            }
                        }
                    } catch (IOException e3) {
                        throw new ufi(3, null, e3);
                    }
                }
                return e();
            }
        } catch (FileNotFoundException e4) {
            throw new ufi(1, null, e4);
        } catch (IOException e5) {
            try {
                return e();
            } catch (ufi unused2) {
                throw new ufi(4, null, e5);
            }
        }
    }
}
