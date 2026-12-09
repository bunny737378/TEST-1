package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d98 {
    public final Context a;
    public final vc8 b;
    public final pub c;

    public d98(Context context, vc8 vc8Var, pub pubVar) {
        context.getClass();
        vc8Var.getClass();
        pubVar.getClass();
        this.a = context;
        this.b = vc8Var;
        this.c = pubVar;
    }

    public static void a(InputStream inputStream, File file, long j, et5 et5Var) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[65536];
            long j2 = 0;
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    if (j2 == 0) {
                        throw new IOException("empty file");
                    }
                    fileOutputStream.close();
                    return;
                } else {
                    j2 += (long) i;
                    if (j2 > j) {
                        throw ((Throwable) et5Var.b());
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static void b(String str, File file, long j, et5 et5Var) {
        if (!edg.E0(str, "https://", false)) {
            ds.i("only https links are downloaded");
            return;
        }
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
        uRLConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                throw new IOException("http " + httpURLConnection.getResponseCode());
            }
            if (httpURLConnection.getContentLengthLong() > j) {
                throw ((Throwable) et5Var.b());
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                inputStream.getClass();
                a(inputStream, file, j, et5Var);
                inputStream.close();
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[4];
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    if (!edg.t0(bArr).equals("GIF8")) {
                        throw new IOException("not a gif");
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    nal.g(inputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            httpURLConnection.disconnect();
            throw th5;
        }
    }

    public static File c(File file, String str, String str2) {
        gu3 gu3Var = gu3.a;
        b9e b9eVarT = d9e.T(new rw7((byte) 22), Long.valueOf(gu3.A()));
        sm4 sm4Var = new sm4((Object) file, (Object) str, (Object) str2, (byte) 15);
        Iterator it = b9eVarT.iterator();
        while (it.hasNext()) {
            File file2 = (File) sm4Var.j(it.next());
            if (!file2.exists()) {
                return file2;
            }
        }
        vbd.m("Sequence contains no element matching the predicate.");
        return null;
    }

    public final Object d(la3 la3Var) {
        ay3 ay3Var = xc4.a;
        Object objT = i53.T(gx3.u, new cr(this, null, (byte) 15), la3Var);
        return objT == jc3.q ? objT : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r7 == r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.la3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.v88
            if (r0 == 0) goto L13
            r0 = r7
            v88 r0 = (defpackage.v88) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            v88 r0 = new v88
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r7)
            goto L5c
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            defpackage.d26.N(r7)
            goto L44
        L35:
            defpackage.d26.N(r7)
            vc8 r6 = r6.b
            cc8 r6 = r6.f
            r0.x = r4
            java.lang.Object r7 = defpackage.bf3.v(r6, r0)
            if (r7 == r5) goto L5b
        L44:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L5f
            r0.x = r3
            ay3 r6 = defpackage.xc4.a
            gx3 r6 = defpackage.gx3.u
            pu4 r1 = new pu4
            r3 = 20
            r1.<init>(r7, r2, r3)
            java.lang.Object r7 = defpackage.i53.T(r6, r1, r0)
            if (r7 != r5) goto L5c
        L5b:
            return r5
        L5c:
            gt0 r7 = (defpackage.gt0) r7
            return r7
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d98.e(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Uri uri, la3 la3Var) {
        w88 w88Var;
        String str;
        if (la3Var instanceof w88) {
            w88Var = (w88) la3Var;
            int i = w88Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w88Var.x = i - Integer.MIN_VALUE;
            } else {
                w88Var = new w88(this, la3Var);
            }
        } else {
            w88Var = new w88(this, la3Var);
        }
        Object obj = w88Var.v;
        int i2 = w88Var.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        Context context = this.a;
        String type = context.getContentResolver().getType(uri);
        if (type == null) {
            str = "jpg";
        } else {
            int iHashCode = type.hashCode();
            if (iHashCode != -1487018032) {
                if (iHashCode != -879267568) {
                    if (iHashCode == -879258763 && type.equals("image/png")) {
                        str = "png";
                    } else {
                        str = "jpg";
                    }
                } else if (type.equals("image/gif")) {
                    str = "gif";
                } else {
                    str = "jpg";
                }
            } else if (type.equals("image/webp")) {
                str = "webp";
            } else {
                str = "jpg";
            }
        }
        File file = new File(context.getFilesDir(), "profile_cover");
        file.mkdirs();
        File fileC = c(file, "cover", str);
        gt5 u88Var = new u88(this, uri, (byte) 0);
        w88Var.x = 1;
        Object objI = i(fileC, u88Var, w88Var);
        Object obj2 = jc3.q;
        return objI == obj2 ? obj2 : objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, la3 la3Var) {
        x88 x88Var;
        if (la3Var instanceof x88) {
            x88Var = (x88) la3Var;
            int i = x88Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x88Var.x = i - Integer.MIN_VALUE;
            } else {
                x88Var = new x88(this, la3Var);
            }
        } else {
            x88Var = new x88(this, la3Var);
        }
        Object obj = x88Var.v;
        int i2 = x88Var.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        File file = new File(this.a.getFilesDir(), "profile_cover");
        file.mkdirs();
        File fileC = c(file, "cover", "gif");
        gt5 bf6Var = new bf6(this, str, (byte) 10);
        x88Var.x = 1;
        Object objI = i(fileC, bf6Var, x88Var);
        Object obj2 = jc3.q;
        return objI == obj2 ? obj2 : objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Bitmap bitmap, la3 la3Var) {
        y88 y88Var;
        if (la3Var instanceof y88) {
            y88Var = (y88) la3Var;
            int i = y88Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                y88Var.x = i - Integer.MIN_VALUE;
            } else {
                y88Var = new y88(this, la3Var);
            }
        } else {
            y88Var = new y88(this, la3Var);
        }
        Object obj = y88Var.v;
        int i2 = y88Var.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        File file = new File(this.a.getFilesDir(), "profile");
        file.mkdirs();
        File fileC = c(file, "avatar", "png");
        gt5 or4Var = new or4(bitmap, (byte) 27);
        y88Var.x = 1;
        Object objI = i(fileC, or4Var, y88Var);
        Object obj2 = jc3.q;
        return objI == obj2 ? obj2 : objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(File file, gt5 gt5Var, la3 la3Var) {
        z88 z88Var;
        if (la3Var instanceof z88) {
            z88Var = (z88) la3Var;
            int i = z88Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z88Var.x = i - Integer.MIN_VALUE;
            } else {
                z88Var = new z88(this, la3Var);
            }
        } else {
            z88Var = new z88(this, la3Var);
        }
        Object objT = z88Var.v;
        int i2 = z88Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objT);
            ay3 ay3Var = xc4.a;
            gx3 gx3Var = gx3.u;
            p6 p6Var = new p6((byte) 25, ja3Var, gt5Var, file);
            z88Var.x = 1;
            objT = i53.T(gx3Var, p6Var, z88Var);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        return ((dcd) objT).q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Uri uri, la3 la3Var) {
        a98 a98Var;
        if (la3Var instanceof a98) {
            a98Var = (a98) la3Var;
            int i = a98Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a98Var.x = i - Integer.MIN_VALUE;
            } else {
                a98Var = new a98(this, la3Var);
            }
        } else {
            a98Var = new a98(this, la3Var);
        }
        Object obj = a98Var.v;
        int i2 = a98Var.x;
        byte b = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        File file = new File(this.a.getFilesDir(), "profile");
        file.mkdirs();
        File fileC = c(file, "avatar", "gif");
        gt5 u88Var = new u88(this, uri, b);
        a98Var.x = 1;
        Object objI = i(fileC, u88Var, a98Var);
        Object obj2 = jc3.q;
        return objI == obj2 ? obj2 : objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        b98 b98Var;
        if (la3Var instanceof b98) {
            b98Var = (b98) la3Var;
            int i = b98Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b98Var.x = i - Integer.MIN_VALUE;
            } else {
                b98Var = new b98(this, la3Var);
            }
        } else {
            b98Var = new b98(this, la3Var);
        }
        Object obj = b98Var.v;
        int i2 = b98Var.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        File file = new File(this.a.getFilesDir(), "profile");
        file.mkdirs();
        File fileC = c(file, "avatar", "gif");
        gt5 bf6Var = new bf6(this, str, (byte) 11);
        b98Var.x = 1;
        Object objI = i(fileC, bf6Var, b98Var);
        Object obj2 = jc3.q;
        return objI == obj2 ? obj2 : objI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(byte[] bArr, String str, la3 la3Var) {
        c98 c98Var;
        if (la3Var instanceof c98) {
            c98Var = (c98) la3Var;
            int i = c98Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                c98Var.x = i - Integer.MIN_VALUE;
            } else {
                c98Var = new c98(this, la3Var);
            }
        } else {
            c98Var = new c98(this, la3Var);
        }
        Object obj = c98Var.v;
        int i2 = c98Var.x;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        String str2 = edg.x0(str, "gif", true) ? "gif" : "png";
        File file = new File(this.a.getFilesDir(), "profile");
        file.mkdirs();
        File fileC = c(file, "avatar", str2);
        gt5 or4Var = new or4(bArr, (byte) 26);
        c98Var.x = 1;
        Object objI = i(fileC, or4Var, c98Var);
        Object obj2 = jc3.q;
        return objI == obj2 ? obj2 : objI;
    }
}
