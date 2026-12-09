package defpackage;

import android.app.BroadcastOptions;
import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class sbl implements a6l {
    public static volatile sbl d0;
    public oal A;
    public final i0l C;
    public l3l D;
    public final f4l E;
    public boolean G;
    public long H;
    public ArrayList J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public FileLock P;
    public FileChannel Q;
    public ArrayList R;
    public ArrayList S;
    public final HashMap U;
    public final HashMap V;
    public final HashMap W;
    public v0l Y;
    public String Z;
    public a0l a0;
    public long b0;
    public final c4l q;
    public final u2l t;
    public wzk u;
    public z2l v;
    public j2l w;
    public lmk x;
    public final ybl y;
    public u2l z;
    public final AtomicBoolean F = new AtomicBoolean(false);
    public long I = -4611686018427387904L;
    public final HashMap X = new HashMap();
    public final vmb c0 = new vmb((Object) this, (byte) 21);
    public long T = -1;
    public final ebl B = new ebl(this);

    public sbl(is isVar) {
        this.E = f4l.a(isVar.a, null, null, null);
        ybl yblVar = new ybl(this);
        yblVar.c0();
        this.y = yblVar;
        u2l u2lVar = new u2l(this, (byte) 0);
        u2lVar.c0();
        this.t = u2lVar;
        c4l c4lVar = new c4l(this);
        c4lVar.c0();
        this.q = c4lVar;
        this.C = new i0l(this);
        this.U = new HashMap();
        this.V = new HashMap();
        this.W = new HashMap();
        g().j0(new m70(this, isVar));
    }

    public static sbl B(Service service) {
        ual.p(service.getApplicationContext());
        if (d0 == null) {
            synchronized (sbl.class) {
                if (d0 == null) {
                    d0 = new sbl(new is(service));
                }
            }
        }
        return d0;
    }

    public static final void C(k6l k6lVar, int i, String str) {
        List listH = k6lVar.h();
        for (int i2 = 0; i2 < listH.size(); i2++) {
            if ("_err".equals(((v6l) listH.get(i2)).u())) {
                return;
            }
        }
        t6l t6lVarF = v6l.F();
        t6lVarF.h("_err");
        t6lVarF.j(i);
        v6l v6lVar = (v6l) t6lVarF.e();
        t6l t6lVarF2 = v6l.F();
        t6lVarF2.h("_ev");
        t6lVarF2.i(str);
        v6l v6lVar2 = (v6l) t6lVarF2.e();
        k6lVar.k(v6lVar);
        k6lVar.k(v6lVar2);
    }

    public static final void D(k6l k6lVar, String str) {
        List listH = k6lVar.h();
        for (int i = 0; i < listH.size(); i++) {
            if (str.equals(((v6l) listH.get(i)).u())) {
                k6lVar.m(i);
                return;
            }
        }
    }

    public static void U(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    public static final boolean V(vel velVar) {
        return !TextUtils.isEmpty(velVar.t);
    }

    public static final void W(bbl bblVar) {
        if (bblVar == null) {
            ds.r("Upload Component not created");
        } else {
            if (bblVar.u) {
                return;
            }
            ds.r("Component not initialized: ".concat(String.valueOf(bblVar.getClass())));
        }
    }

    public static final Boolean f0(vel velVar) {
        Boolean bool = velVar.H;
        String str = velVar.U;
        if (!TextUtils.isEmpty(str)) {
            int iOrdinal = ((izk) exi.b(str).t).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004c  */
    /* JADX WARN: Code duplicated, block: B:14:0x004e A[PHI: r11
      0x004e: PHI (r11v12 int) = (r11v2 int), (r11v0 int) binds: [B:12:0x004a, B:10:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x015e A[Catch: all -> 0x0177, TryCatch #1 {all -> 0x0177, blocks: (B:6:0x0034, B:16:0x0051, B:49:0x0161, B:21:0x006b, B:26:0x00c7, B:25:0x00b5, B:27:0x00cc, B:30:0x00e2, B:34:0x00f8, B:36:0x0110, B:38:0x012b, B:40:0x0134, B:42:0x013a, B:43:0x013e, B:45:0x0147, B:47:0x0156, B:48:0x015e, B:37:0x011c, B:31:0x00e9, B:33:0x00f2), top: B:60:0x0034, outer: #0 }] */
    public final void A(String str, int i, IOException iOException, byte[] bArr, Map map) {
        boolean z;
        u2l u2lVar = this.t;
        g().P();
        n0();
        ual.m(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th) {
                this.M = false;
                P();
                throw th;
            }
        }
        h2l h2lVar = d().F;
        Integer numValueOf = Integer.valueOf(bArr.length);
        h2lVar.b("onConfigFetched. Response size", numValueOf);
        ybl yblVar = this.y;
        W(yblVar);
        yblVar.i0(map);
        wzk wzkVar = this.u;
        W(wzkVar);
        wzkVar.P0();
        try {
            wzk wzkVar2 = this.u;
            W(wzkVar2);
            f0l f0lVarG1 = wzkVar2.g1(str);
            if (i == 200 || i == 204) {
                if (iOException == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (i == 304) {
                i = 304;
                if (iOException == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (f0lVarG1 == null) {
                d().A.b("App does not exist in onConfigFetched. appId", k2l.d0(str));
            } else {
                c4l c4lVar = this.q;
                if (z || i == 404) {
                    l0();
                    String strO0 = ybl.o0("Last-Modified", map);
                    l0();
                    String strO1 = ybl.o0("ETag", map);
                    if (i == 404 || i == 304) {
                        W(c4lVar);
                        if (c4lVar.l0(str) == null) {
                            W(c4lVar);
                            c4lVar.m0(str, null, null, null);
                        }
                    } else {
                        W(c4lVar);
                        c4lVar.m0(str, bArr, strO0, strO1);
                    }
                    e().getClass();
                    f0lVarG1.f(System.currentTimeMillis());
                    wzk wzkVar3 = this.u;
                    W(wzkVar3);
                    wzkVar3.f0(f0lVarG1, false);
                    if (i == 404) {
                        d().C.b("Config not found. Using empty config. appId", str);
                    } else {
                        d().F.c(Integer.valueOf(i), numValueOf, "Successfully fetched config. Got network response. code, size");
                    }
                    W(u2lVar);
                    if (u2lVar.e0() && N()) {
                        r();
                    } else {
                        W(u2lVar);
                        if (u2lVar.e0()) {
                            wzk wzkVar4 = this.u;
                            W(wzkVar4);
                            if (wzkVar4.k0(f0lVarG1.H())) {
                                u(f0lVarG1.H());
                            } else {
                                O();
                            }
                        } else {
                            O();
                        }
                    }
                } else {
                    e().getClass();
                    f0lVarG1.g(System.currentTimeMillis());
                    wzk wzkVar5 = this.u;
                    W(wzkVar5);
                    wzkVar5.f0(f0lVarG1, false);
                    d().F.c(Integer.valueOf(i), iOException, "Fetching config failed. code, error");
                    W(c4lVar);
                    c4lVar.P();
                    c4lVar.F.put(str, null);
                    e3l e3lVar = this.A.A;
                    e().getClass();
                    e3lVar.b(System.currentTimeMillis());
                    if (i == 503 || i == 429) {
                        e3l e3lVar2 = this.A.y;
                        e().getClass();
                        e3lVar2.b(System.currentTimeMillis());
                    }
                    O();
                }
            }
            wzk wzkVar6 = this.u;
            W(wzkVar6);
            wzkVar6.Q0();
            wzk wzkVar7 = this.u;
            W(wzkVar7);
            wzkVar7.R0();
            this.M = false;
            P();
        } catch (Throwable th2) {
            wzk wzkVar8 = this.u;
            W(wzkVar8);
            wzkVar8.R0();
            throw th2;
        }
    }

    public final int E(String str, vmb vmbVar) throws Throwable {
        izk izkVarE0;
        c4l c4lVar = this.q;
        i4l i4lVarQ0 = c4lVar.q0(str);
        kzk kzkVar = kzk.w;
        if (i4lVarQ0 == null) {
            vmbVar.t(kzkVar, fzk.FAILSAFE);
            return 1;
        }
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(str);
        if (f0lVarG1 == null || ((izk) exi.b(f0lVarG1.s()).t) != izk.u || (izkVarE0 = c4lVar.e0(str, kzkVar)) == izk.t) {
            vmbVar.t(kzkVar, fzk.REMOTE_DEFAULT);
            if (c4lVar.p0(str, kzkVar)) {
                return 0;
            }
        } else {
            vmbVar.t(kzkVar, fzk.REMOTE_ENFORCED_DEFAULT);
            if (izkVarE0 == izk.w) {
                return 0;
            }
        }
        return 1;
    }

    public final HashMap F(n6l n6lVar) {
        Serializable serializableT0;
        HashMap map = new HashMap();
        l0();
        HashMap map2 = new HashMap();
        for (v6l v6lVar : n6lVar.v()) {
            if (v6lVar.u().startsWith("gad_") && (serializableT0 = ybl.t0(v6lVar)) != null) {
                map2.put(v6lVar.u(), serializableT0);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    public final void G() {
        g().P();
        a0l a0lVar = this.a0;
        byte b = 4;
        f4l f4lVar = this.E;
        if (a0lVar == null) {
            a0lVar = new a0l(this, f4lVar, b);
            this.a0 = a0lVar;
        }
        if (a0lVar.c()) {
            return;
        }
        wzk wzkVar = this.u;
        W(wzkVar);
        if (wzkVar.j0(null, yal.d(g2l.w), 1).isEmpty()) {
            return;
        }
        e().getClass();
        long jMax = Math.max(0L, ((Long) z0l.O.a(null)).longValue() - (SystemClock.elapsedRealtime() - this.b0));
        d().F.b("[sgtm] Scheduling process next sGTM batch runnable, delay in ms", Long.valueOf(jMax));
        a0l a0lVar2 = this.a0;
        if (a0lVar2 == null) {
            a0lVar2 = new a0l(this, f4lVar, b);
            this.a0 = a0lVar2;
        }
        a0lVar2.b(jMax);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0341 A[EDGE_INSN: B:104:0x0341->B:105:0x0342 BREAK  A[LOOP:2: B:97:0x030f->B:102:0x0327], PHI: r2
      0x0341: PHI (r2v98 boolean) = (r2v97 boolean), (r2v182 boolean), (r2v182 boolean) binds: [B:86:0x02bc, B:95:0x0303, B:450:0x0341] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0366  */
    /* JADX WARN: Code duplicated, block: B:116:0x0377 A[Catch: all -> 0x0e96, TRY_ENTER, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0385 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x03a8 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03b7 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x040e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0414 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0473 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0477  */
    /* JADX WARN: Code duplicated, block: B:143:0x04e1 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x04ef A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x04f7 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0501  */
    /* JADX WARN: Code duplicated, block: B:151:0x0508 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x050a A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x050e  */
    /* JADX WARN: Code duplicated, block: B:154:0x050f A[DONT_INVERT, PHI: r2
      0x050f: PHI (r2v114 t6l) = (r2v113 t6l), (r2v121 t6l) binds: [B:150:0x0506, B:153:0x050e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x0511 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0530 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:173:0x059d A[PHI: r3
      0x059d: PHI (r3v31 i7l) = (r3v30 i7l), (r3v30 i7l), (r3v34 i7l) binds: [B:176:0x05af, B:178:0x05c0, B:172:0x059b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:288:0x08c8 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x08d1 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:292:0x08d7 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:373:0x0c06 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:375:0x0c1d A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:381:0x0c49 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:383:0x0c57 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:384:0x0c64 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:386:0x0c7f A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:388:0x0c87 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:389:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:392:0x0cd1 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:396:0x0d09 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:401:0x0d82 A[Catch: all -> 0x0e96, TRY_LEAVE, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:404:0x0d9e A[Catch: SQLiteException -> 0x0db2, all -> 0x0e96, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x0db2, blocks: (B:402:0x0d8f, B:404:0x0d9e), top: B:437:0x0d8f, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:410:0x0de4 A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:415:0x0e09 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:416:0x0e0b A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:420:0x0e3a A[Catch: all -> 0x0e96, TryCatch #1 {all -> 0x0e96, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:17:0x004f, B:22:0x005f, B:24:0x0068, B:26:0x006e, B:27:0x009b, B:30:0x00bd, B:33:0x00e9, B:35:0x00fd, B:37:0x0111, B:38:0x0128, B:40:0x0161, B:42:0x0179, B:44:0x0183, B:246:0x07d1, B:46:0x01b0, B:49:0x01c6, B:51:0x01cc, B:53:0x01d2, B:67:0x0215, B:69:0x0227, B:72:0x0245, B:74:0x024b, B:76:0x025b, B:78:0x0269, B:80:0x0279, B:81:0x0284, B:82:0x0287, B:84:0x0291, B:85:0x029f, B:87:0x02be, B:89:0x02d3, B:91:0x02df, B:93:0x02f1, B:94:0x02fb, B:96:0x0305, B:97:0x030f, B:100:0x0317, B:102:0x0327, B:103:0x032a, B:106:0x0344, B:158:0x0549, B:159:0x054c, B:162:0x0558, B:165:0x0569, B:167:0x057a, B:169:0x0586, B:202:0x063f, B:204:0x0645, B:206:0x064b, B:208:0x065f, B:212:0x0687, B:209:0x0663, B:211:0x0670, B:213:0x0693, B:215:0x0699, B:216:0x06a5, B:218:0x06ab, B:220:0x06bb, B:222:0x06c5, B:223:0x06d8, B:225:0x06de, B:226:0x06f9, B:228:0x06ff, B:229:0x071d, B:230:0x072c, B:234:0x0757, B:231:0x0734, B:233:0x0742, B:235:0x075f, B:236:0x077e, B:238:0x0784, B:240:0x0797, B:241:0x07a4, B:243:0x07ab, B:245:0x07bb, B:174:0x05a1, B:177:0x05b1, B:180:0x05c4, B:182:0x05d5, B:184:0x05e1, B:186:0x05ee, B:189:0x05fc, B:191:0x0606, B:193:0x0610, B:196:0x061b, B:198:0x0621, B:200:0x0631, B:201:0x063c, B:113:0x0369, B:116:0x0377, B:118:0x0385, B:123:0x03da, B:119:0x03a8, B:121:0x03b7, B:127:0x03e5, B:130:0x0414, B:131:0x0438, B:133:0x0473, B:135:0x0479, B:138:0x0485, B:140:0x04c0, B:141:0x04db, B:143:0x04e1, B:145:0x04ef, B:149:0x0503, B:146:0x04f7, B:152:0x050a, B:155:0x0511, B:156:0x0530, B:56:0x01db, B:58:0x01e8, B:60:0x01f6, B:62:0x01fc, B:66:0x0207, B:251:0x07f0, B:253:0x07fe, B:279:0x089c, B:255:0x0804, B:257:0x0818, B:260:0x0829, B:262:0x083b, B:264:0x0847, B:278:0x0893, B:266:0x084f, B:268:0x0859, B:271:0x086a, B:273:0x087c, B:275:0x0888, B:283:0x08a9, B:285:0x08b7, B:287:0x08c0, B:298:0x08f2, B:288:0x08c8, B:290:0x08d1, B:292:0x08d7, B:295:0x08e3, B:297:0x08ed, B:299:0x08f5, B:300:0x0901, B:303:0x0909, B:305:0x091b, B:306:0x0926, B:308:0x092e, B:312:0x095b, B:314:0x0977, B:316:0x098a, B:318:0x09a6, B:320:0x09b9, B:321:0x09e0, B:323:0x09e6, B:325:0x09fa, B:326:0x0a08, B:328:0x0a18, B:329:0x0a26, B:330:0x0a29, B:332:0x0a73, B:334:0x0a79, B:340:0x0aa4, B:342:0x0aac, B:343:0x0aca, B:345:0x0ad0, B:346:0x0ae4, B:348:0x0b3f, B:349:0x0b42, B:351:0x0b54, B:371:0x0c00, B:373:0x0c06, B:375:0x0c1d, B:376:0x0c20, B:378:0x0c32, B:380:0x0c38, B:386:0x0c7f, B:388:0x0c87, B:390:0x0c99, B:392:0x0cd1, B:394:0x0cf6, B:397:0x0d28, B:398:0x0d2c, B:399:0x0d36, B:401:0x0d82, B:402:0x0d8f, B:404:0x0d9e, B:407:0x0db3, B:409:0x0dcc, B:396:0x0d09, B:410:0x0de4, B:411:0x0de9, B:381:0x0c49, B:383:0x0c57, B:384:0x0c64, B:412:0x0dea, B:413:0x0e03, B:416:0x0e0b, B:417:0x0e10, B:418:0x0e20, B:420:0x0e3a, B:421:0x0e55, B:422:0x0e5d, B:426:0x0e7b, B:425:0x0e68, B:352:0x0b6d, B:354:0x0b75, B:356:0x0b85, B:358:0x0b8c, B:363:0x0ba1, B:365:0x0ba8, B:367:0x0bef, B:369:0x0bf6, B:368:0x0bf3, B:364:0x0ba5, B:357:0x0b89, B:335:0x0a89, B:337:0x0a8f, B:339:0x0a95, B:319:0x09b6, B:315:0x0987, B:309:0x0934, B:311:0x093a, B:427:0x0e85, B:21:0x005b), top: B:436:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:465:0x03e0 A[EDGE_INSN: B:465:0x03e0->B:124:0x03e0 BREAK  A[LOOP:9: B:113:0x0369->B:123:0x03da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x0503 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x0e10 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0205  */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r0v94 */
    public final boolean H(String str, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        ebl eblVar;
        int i;
        f4l f4lVar;
        i7l i7lVar;
        int i2;
        int i3;
        wzk wzkVarI0;
        ArrayList arrayList;
        StringBuilder sb;
        int i4;
        int iDelete;
        wzk wzkVarI1;
        s4l s4lVarL0;
        long j2;
        ?? r0;
        wzk wzkVarI2;
        f4l f4lVar2;
        k7l k7lVar;
        long jCurrentTimeMillis;
        long jE2;
        x0l x0lVar;
        ContentValues contentValues;
        boolean zC0;
        v6l v6lVarN0;
        Long lValueOf;
        String str2;
        boolean z4;
        boolean z5;
        int i5;
        boolean z6;
        boolean z7;
        String str3;
        t6l t6lVar;
        boolean z8;
        int i6;
        int i7;
        v6l v6lVarJ;
        i7l i7lVar2;
        int i8;
        int i9;
        String str4;
        int i10;
        int i11;
        int i12;
        String str5 = "_ai";
        String str6 = "1";
        String str7 = "purchase";
        String str8 = "items";
        i0().P0();
        try {
            e9a e9aVar = new e9a(this);
            boolean zIsEmpty = TextUtils.isEmpty(str);
            ebl eblVar2 = this.B;
            if (!zIsEmpty && g0().j0(str, z0l.M) && g0().j0(str, z0l.N)) {
                eblVar2.P();
                if (eblVar2.b0(str).c == g2l.w) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            i0().s0(str, j, z ? -1L : this.T, e9aVar);
            ArrayList arrayList2 = (ArrayList) e9aVar.d;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                i0().Q0();
                z2 = false;
            } else {
                i7l i7lVar3 = (i7l) ((k7l) e9aVar.b).k();
                i7lVar3.c();
                ((k7l) i7lVar3.t).f0();
                boolean zJ0 = g0().j0(null, z0l.n1);
                k6l k6lVar = null;
                k6l k6lVar2 = null;
                int i13 = -1;
                int i14 = 0;
                int i15 = 0;
                int i16 = -1;
                boolean z9 = false;
                boolean z10 = false;
                while (true) {
                    int size = ((ArrayList) e9aVar.d).size();
                    z3 = zJ0;
                    eblVar = eblVar2;
                    i = i15;
                    String str9 = str8;
                    f4lVar = this.E;
                    i7lVar = i7lVar3;
                    if (i14 >= size) {
                        break;
                    }
                    k6l k6lVar3 = (k6l) ((n6l) ((ArrayList) e9aVar.d).get(i14)).k();
                    int i17 = i14;
                    if (h0().n0(((k7l) e9aVar.b).t(), k6lVar3.n())) {
                        if (g0().j0(((k7l) e9aVar.b).t(), z0l.Q0) && g0().j0(((k7l) e9aVar.b).t(), z0l.T0)) {
                            i0().K0(1L, 0L, ((k7l) e9aVar.b).t(), "event_dropped_count", "blocklisted");
                        }
                        d().A.c(k2l.d0(((k7l) e9aVar.b).t()), f4lVar.B.a(k6lVar3.n()), "Dropping blocked raw event. appId");
                        if (!str6.equals(h0().b(((k7l) e9aVar.b).t(), "measurement.upload.blacklist_internal")) && !str6.equals(h0().b(((k7l) e9aVar.b).t(), "measurement.upload.blacklist_public")) && !"_err".equals(k6lVar3.n())) {
                            m0();
                            gcl.t0(this.c0, ((k7l) e9aVar.b).t(), 11, "_ev", k6lVar3.n(), 0);
                        }
                        int i18 = i16;
                        str3 = str5;
                        i8 = i18;
                        str7 = str7;
                        i15 = i;
                        str4 = str9;
                        i7lVar2 = i7lVar;
                        i10 = i17;
                    } else {
                        String strN = k6lVar3.n();
                        int i19 = i16;
                        if (strN.equals(str7) || strN.equals("_iap") || strN.equals("ecommerce_purchase") || strN.equals("in_app_purchase")) {
                            t6l t6lVarF = v6l.F();
                            t6lVarF.h("_ct");
                            if (z9) {
                                str2 = "returning";
                            } else {
                                String strT = ((k7l) e9aVar.b).t();
                                if (S(strT, str7) && S(strT, "_iap") && S(strT, "ecommerce_purchase")) {
                                    str2 = "new";
                                } else {
                                    str2 = "returning";
                                }
                            }
                            t6lVarF.i(str2);
                            k6lVar3.k((v6l) t6lVarF.e());
                            z9 = true;
                        }
                        if (k6lVar3.n().equals(zsk.e0(str5, jn4.n, jn4.k))) {
                            k6lVar3.o(str5);
                            d().F.a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(d().f0(), 5)) {
                                for (int i20 = 0; i20 < k6lVar3.i(); i20++) {
                                    if ("ad_platform".equals(k6lVar3.j(i20).u()) && !k6lVar3.j(i20).w().isEmpty() && "admob".equalsIgnoreCase(k6lVar3.j(i20).w())) {
                                        d().C.a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                }
                            }
                        }
                        if (k6lVar3.n().equals("in_app_purchase")) {
                            k6lVar3.o("_iap");
                            d().F.a("Renaming in_app_purchase to _iap");
                        }
                        boolean zO0 = h0().o0(((k7l) e9aVar.b).t(), k6lVar3.n());
                        if (!"_iap".equals(k6lVar3.n())) {
                            break;
                            break;
                        }
                        zO0 = x(k6lVar3);
                        l0();
                        v6l v6lVarN1 = ybl.n0("_o", (n6l) k6lVar3.e());
                        if (v6lVarN1 != null && !"auto".equals(v6lVarN1.w())) {
                            String strT2 = ((k7l) e9aVar.b).t();
                            if ("_iap".equals(k6lVar3.n())) {
                                M(k6lVar3, "value", strT2);
                                M(k6lVar3, "price", strT2);
                            }
                        }
                        if (!"_iap".equals(k6lVar3.n())) {
                            break;
                            break;
                        }
                        ArrayList arrayList3 = new ArrayList(k6lVar3.h());
                        int i21 = 0;
                        while (true) {
                            if (i21 >= arrayList3.size()) {
                                t6l t6lVarF2 = v6l.F();
                                t6lVarF2.h("quantity");
                                t6lVarF2.j(1L);
                                k6lVar3.k((v6l) t6lVarF2.e());
                                break;
                            }
                            if ("quantity".equals(((v6l) arrayList3.get(i21)).u())) {
                                break;
                            }
                            i21++;
                        }
                        if (zO0) {
                            z4 = false;
                            z5 = false;
                            i5 = 0;
                            while (true) {
                                z6 = zO0;
                                z7 = z4;
                                if (i5 < k6lVar3.i()) {
                                    break;
                                    break;
                                }
                                if ("_c".equals(k6lVar3.j(i5).u())) {
                                    t6l t6lVar2 = (t6l) k6lVar3.j(i5).k();
                                    t6lVar2.j(1L);
                                    v6l v6lVar = (v6l) t6lVar2.e();
                                    k6lVar3.c();
                                    ((n6l) k6lVar3.t).K(i5, v6lVar);
                                    z4 = true;
                                } else {
                                    if ("_r".equals(k6lVar3.j(i5).u())) {
                                        t6l t6lVar3 = (t6l) k6lVar3.j(i5).k();
                                        t6lVar3.j(1L);
                                        v6l v6lVar2 = (v6l) t6lVar3.e();
                                        k6lVar3.c();
                                        ((n6l) k6lVar3.t).K(i5, v6lVar2);
                                        z5 = true;
                                    }
                                    z4 = z7;
                                }
                                i5++;
                                str5 = str5;
                                zO0 = z6;
                            }
                            str3 = str5;
                            if (z7) {
                            }
                            if (!z5) {
                                d().F.b("Marking event as real-time", f4lVar.B.a(k6lVar3.n()));
                                t6l t6lVarF3 = v6l.F();
                                t6lVarF3.h("_r");
                                t6lVarF3.j(1L);
                                k6lVar3.l(t6lVarF3);
                            }
                            if (i0().g0(b(), ((k7l) e9aVar.b).t(), 1L, false, false, false, false, true, false).e > g0().h0(((k7l) e9aVar.b).t(), z0l.p)) {
                                D(k6lVar3, "_r");
                            } else {
                                z10 = true;
                            }
                            if (gcl.e1(k6lVar3.n())) {
                                d().A.b("Too many conversions. Not logging as conversion. appId", k2l.d0(((k7l) e9aVar.b).t()));
                                t6lVar = null;
                                z8 = false;
                                i7 = -1;
                                for (i6 = 0; i6 < k6lVar3.i(); i6++) {
                                    v6lVarJ = k6lVar3.j(i6);
                                    if ("_c".equals(v6lVarJ.u())) {
                                        t6lVar = (t6l) v6lVarJ.k();
                                        i7 = i6;
                                    } else if ("_err".equals(v6lVarJ.u())) {
                                        z8 = true;
                                    }
                                }
                                if (z8) {
                                    if (t6lVar != null) {
                                        k6lVar3.m(i7);
                                    } else {
                                        t6lVar = null;
                                        if (t6lVar != null) {
                                            t6l t6lVar4 = (t6l) t6lVar.clone();
                                            t6lVar4.h("_err");
                                            t6lVar4.j(10L);
                                            v6l v6lVar3 = (v6l) t6lVar4.e();
                                            k6lVar3.c();
                                            ((n6l) k6lVar3.t).K(i7, v6lVar3);
                                        } else {
                                            d().x.b("Did not find conversion parameter. appId", k2l.d0(((k7l) e9aVar.b).t()));
                                        }
                                    }
                                } else if (t6lVar != null) {
                                    t6l t6lVar5 = (t6l) t6lVar.clone();
                                    t6lVar5.h("_err");
                                    t6lVar5.j(10L);
                                    v6l v6lVar4 = (v6l) t6lVar5.e();
                                    k6lVar3.c();
                                    ((n6l) k6lVar3.t).K(i7, v6lVar4);
                                } else {
                                    d().x.b("Did not find conversion parameter. appId", k2l.d0(((k7l) e9aVar.b).t()));
                                }
                            }
                        } else {
                            l0();
                            String strN2 = k6lVar3.n();
                            ual.m(strN2);
                            if (strN2.hashCode() == 95027 && strN2.equals("_ui")) {
                                z4 = false;
                                z5 = false;
                                i5 = 0;
                                while (true) {
                                    z6 = zO0;
                                    z7 = z4;
                                    if (i5 < k6lVar3.i()) {
                                        break;
                                    }
                                    if ("_c".equals(k6lVar3.j(i5).u())) {
                                        t6l t6lVar6 = (t6l) k6lVar3.j(i5).k();
                                        t6lVar6.j(1L);
                                        v6l v6lVar5 = (v6l) t6lVar6.e();
                                        k6lVar3.c();
                                        ((n6l) k6lVar3.t).K(i5, v6lVar5);
                                        z4 = true;
                                    } else {
                                        if ("_r".equals(k6lVar3.j(i5).u())) {
                                            t6l t6lVar7 = (t6l) k6lVar3.j(i5).k();
                                            t6lVar7.j(1L);
                                            v6l v6lVar6 = (v6l) t6lVar7.e();
                                            k6lVar3.c();
                                            ((n6l) k6lVar3.t).K(i5, v6lVar6);
                                            z5 = true;
                                        }
                                        z4 = z7;
                                    }
                                    i5++;
                                    str5 = str5;
                                    zO0 = z6;
                                }
                                str3 = str5;
                                if (z7 && z6) {
                                    d().F.b("Marking event as conversion", f4lVar.B.a(k6lVar3.n()));
                                    t6l t6lVarF4 = v6l.F();
                                    t6lVarF4.h("_c");
                                    t6lVarF4.j(1L);
                                    k6lVar3.l(t6lVarF4);
                                }
                                if (!z5) {
                                    d().F.b("Marking event as real-time", f4lVar.B.a(k6lVar3.n()));
                                    t6l t6lVarF5 = v6l.F();
                                    t6lVarF5.h("_r");
                                    t6lVarF5.j(1L);
                                    k6lVar3.l(t6lVarF5);
                                }
                                if (i0().g0(b(), ((k7l) e9aVar.b).t(), 1L, false, false, false, false, true, false).e > g0().h0(((k7l) e9aVar.b).t(), z0l.p)) {
                                    D(k6lVar3, "_r");
                                } else {
                                    z10 = true;
                                }
                                if (gcl.e1(k6lVar3.n()) && z6 && i0().g0(b(), ((k7l) e9aVar.b).t(), 1L, false, false, true, false, false, false).c > g0().h0(((k7l) e9aVar.b).t(), z0l.o)) {
                                    d().A.b("Too many conversions. Not logging as conversion. appId", k2l.d0(((k7l) e9aVar.b).t()));
                                    t6lVar = null;
                                    z8 = false;
                                    i7 = -1;
                                    while (i6 < k6lVar3.i()) {
                                        v6lVarJ = k6lVar3.j(i6);
                                        if ("_c".equals(v6lVarJ.u())) {
                                            t6lVar = (t6l) v6lVarJ.k();
                                            i7 = i6;
                                        } else if ("_err".equals(v6lVarJ.u())) {
                                            z8 = true;
                                        }
                                    }
                                    if (z8) {
                                        if (t6lVar != null) {
                                            t6l t6lVar8 = (t6l) t6lVar.clone();
                                            t6lVar8.h("_err");
                                            t6lVar8.j(10L);
                                            v6l v6lVar7 = (v6l) t6lVar8.e();
                                            k6lVar3.c();
                                            ((n6l) k6lVar3.t).K(i7, v6lVar7);
                                        } else {
                                            d().x.b("Did not find conversion parameter. appId", k2l.d0(((k7l) e9aVar.b).t()));
                                        }
                                    } else if (t6lVar != null) {
                                        k6lVar3.m(i7);
                                    } else {
                                        t6lVar = null;
                                        if (t6lVar != null) {
                                            t6l t6lVar9 = (t6l) t6lVar.clone();
                                            t6lVar9.h("_err");
                                            t6lVar9.j(10L);
                                            v6l v6lVar8 = (v6l) t6lVar9.e();
                                            k6lVar3.c();
                                            ((n6l) k6lVar3.t).K(i7, v6lVar8);
                                        } else {
                                            d().x.b("Did not find conversion parameter. appId", k2l.d0(((k7l) e9aVar.b).t()));
                                        }
                                    }
                                }
                            } else {
                                str3 = str5;
                                str7 = str7;
                                z6 = false;
                            }
                        }
                        if (z6) {
                            x(k6lVar3);
                        }
                        if ("_e".equals(k6lVar3.n())) {
                            if (!z3) {
                                l0();
                                if (ybl.n0("_fr", (n6l) k6lVar3.e()) == null) {
                                    if (k6lVar != null && Math.abs(k6lVar.p() - k6lVar3.p()) <= 1000) {
                                        k6l k6lVar4 = (k6l) k6lVar.clone();
                                        if (L(k6lVar3, k6lVar4)) {
                                            i7lVar2 = i7lVar;
                                            i7lVar2.P(i13, k6lVar4);
                                            i8 = i19;
                                            k6lVar = null;
                                            k6lVar2 = null;
                                        }
                                    }
                                    i7lVar2 = i7lVar;
                                    k6lVar2 = k6lVar3;
                                    i8 = i;
                                }
                            }
                            i7lVar2 = i7lVar;
                            i8 = i19;
                        } else {
                            i7lVar2 = i7lVar;
                            if (!"_vs".equals(k6lVar3.n())) {
                                i8 = i19;
                                if (("_f".equals(k6lVar3.n()) || "_v".equals(k6lVar3.n())) && ("_f".equals(k6lVar3.n()) || "_v".equals(k6lVar3.n()))) {
                                    for (int i22 = 0; i22 < k6lVar3.i(); i22++) {
                                        v6l v6lVarJ2 = k6lVar3.j(i22);
                                        if ("_elt".equals(v6lVarJ2.u())) {
                                            k6lVar3.q(v6lVarJ2.y());
                                            k6lVar3.m(i22);
                                            break;
                                        }
                                    }
                                }
                            } else if (z3) {
                                i8 = i19;
                            } else {
                                l0();
                                if (ybl.n0("_et", (n6l) k6lVar3.e()) == null) {
                                    if (k6lVar2 != null && Math.abs(k6lVar2.p() - k6lVar3.p()) <= 1000) {
                                        k6l k6lVar5 = (k6l) k6lVar2.clone();
                                        if (L(k6lVar5, k6lVar3)) {
                                            i8 = i19;
                                            i7lVar2.P(i8, k6lVar5);
                                            k6lVar = null;
                                            k6lVar2 = null;
                                        }
                                    }
                                    i8 = i19;
                                    k6lVar = k6lVar3;
                                    i13 = i;
                                } else {
                                    i8 = i19;
                                }
                            }
                        }
                        if (k6lVar3.t() && !k6lVar3.r()) {
                            long jJ0 = l0().j0(((n6l) k6lVar3.t).I());
                            if (jJ0 != 0) {
                                k6lVar3.s(jJ0);
                            } else if (g0().j0(null, z0l.Q0)) {
                                l0().k0(((k7l) e9aVar.b).t(), ((n6l) k6lVar3.t).I());
                            }
                            k6lVar3.c();
                            ((n6l) k6lVar3.t).t(0L);
                        }
                        if (k6lVar3.i() != 0) {
                            l0();
                            Bundle bundleM0 = ybl.m0(k6lVar3.h());
                            int i23 = 0;
                            while (i23 < k6lVar3.i()) {
                                v6l v6lVarJ3 = k6lVar3.j(i23);
                                String str10 = str9;
                                if (!v6lVarJ3.u().equals(str10) || v6lVarJ3.D().isEmpty()) {
                                    i11 = i13;
                                    i12 = i23;
                                    if (!v6lVarJ3.u().equals(str10)) {
                                        w(k6lVar3.n(), (t6l) v6lVarJ3.k(), bundleM0, ((k7l) e9aVar.b).t());
                                    }
                                } else {
                                    String strT3 = ((k7l) e9aVar.b).t();
                                    List listD = v6lVarJ3.D();
                                    Parcelable[] parcelableArr = new Bundle[listD.size()];
                                    int i24 = 0;
                                    while (i24 < listD.size()) {
                                        v6l v6lVar9 = (v6l) listD.get(i24);
                                        l0();
                                        int i25 = i13;
                                        Bundle bundleM1 = ybl.m0(v6lVar9.D());
                                        Iterator it = v6lVar9.D().iterator();
                                        while (it.hasNext()) {
                                            w(k6lVar3.n(), (t6l) ((v6l) it.next()).k(), bundleM1, strT3);
                                            i23 = i23;
                                            listD = listD;
                                        }
                                        parcelableArr[i24] = bundleM1;
                                        i24++;
                                        i13 = i25;
                                        i23 = i23;
                                        listD = listD;
                                    }
                                    i11 = i13;
                                    i12 = i23;
                                    bundleM0.putParcelableArray(str10, parcelableArr);
                                }
                                i23 = i12 + 1;
                                str9 = str10;
                                i13 = i11;
                            }
                            i9 = i13;
                            str4 = str9;
                            k6lVar3.c();
                            ((n6l) k6lVar3.t).N();
                            ybl yblVarL0 = l0();
                            ArrayList arrayList4 = new ArrayList();
                            for (String str11 : bundleM0.keySet()) {
                                t6l t6lVarF6 = v6l.F();
                                t6lVarF6.h(str11);
                                Object obj = bundleM0.get(str11);
                                if (obj != null) {
                                    yblVarL0.y0(t6lVarF6, obj);
                                    arrayList4.add((v6l) t6lVarF6.e());
                                }
                            }
                            int size2 = arrayList4.size();
                            int i26 = 0;
                            while (i26 < size2) {
                                Object obj2 = arrayList4.get(i26);
                                i26++;
                                k6lVar3.k((v6l) obj2);
                            }
                        } else {
                            i9 = i13;
                            str4 = str9;
                        }
                        i10 = i17;
                        ((ArrayList) e9aVar.d).set(i10, (n6l) k6lVar3.e());
                        i7lVar2.Q(k6lVar3);
                        i15 = i + 1;
                        i13 = i9;
                    }
                    i14 = i10 + 1;
                    String str12 = str3;
                    i16 = i8;
                    str5 = str12;
                    i7lVar3 = i7lVar2;
                    str8 = str4;
                    eblVar2 = eblVar;
                    str6 = str6;
                    str7 = str7;
                    zJ0 = z3;
                }
                int i27 = i16;
                if (z3) {
                    int i28 = i27;
                    i2 = i;
                    for (int i29 = 0; i29 < i2; i29++) {
                        String strY = i7lVar.N(i29).y();
                        if ("_e".equals(strY) || "_vs".equals(strY)) {
                            k6l k6lVar6 = (k6l) i7lVar.N(i29).k();
                            if ("_e".equals(k6lVar6.n())) {
                                l0();
                                if (ybl.n0("_fr", (n6l) k6lVar6.e()) == null) {
                                    if (k6lVar != null && Math.abs(k6lVar.p() - k6lVar6.p()) <= 1000) {
                                        k6l k6lVar7 = (k6l) k6lVar.clone();
                                        if (L(k6lVar6, k6lVar7)) {
                                            i7lVar.P(i13, k6lVar7);
                                            k6lVar = null;
                                            k6lVar2 = null;
                                        }
                                    }
                                    i28 = i29;
                                    k6lVar2 = k6lVar6;
                                }
                            } else if ("_vs".equals(k6lVar6.n())) {
                                l0();
                                if (ybl.n0("_et", (n6l) k6lVar6.e()) == null) {
                                    if (k6lVar2 != null && Math.abs(k6lVar2.p() - k6lVar6.p()) <= 1000) {
                                        k6l k6lVar8 = (k6l) k6lVar2.clone();
                                        if (L(k6lVar8, k6lVar6)) {
                                            i7lVar.P(i28, k6lVar8);
                                            k6lVar = null;
                                            k6lVar2 = null;
                                        }
                                    }
                                    i13 = i29;
                                    k6lVar = k6lVar6;
                                }
                            }
                            i7lVar.O(i29, (n6l) k6lVar6.e());
                        }
                    }
                } else {
                    i2 = i;
                }
                int i30 = 0;
                long jLongValue = 0;
                while (i30 < i2) {
                    n6l n6lVarN = i7lVar.N(i30);
                    if ("_e".equals(n6lVarN.y())) {
                        l0();
                        if (ybl.n0("_fr", n6lVarN) != null) {
                            i7lVar.R(i30);
                            i2--;
                            i30--;
                        } else {
                            l0();
                            v6lVarN0 = ybl.n0("_et", n6lVarN);
                            if (v6lVarN0 == null) {
                                if (v6lVarN0.x()) {
                                    lValueOf = Long.valueOf(v6lVarN0.y());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf == null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        l0();
                        v6lVarN0 = ybl.n0("_et", n6lVarN);
                        if (v6lVarN0 == null) {
                            if (v6lVarN0.x()) {
                                lValueOf = Long.valueOf(v6lVarN0.y());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf == null) {
                            }
                        }
                    }
                    i30++;
                }
                K(i7lVar, jLongValue, false);
                Iterator it2 = i7lVar.L().iterator();
                while (it2.hasNext()) {
                    if ("_s".equals(((n6l) it2.next()).y())) {
                        i0().W0(i7lVar.o(), "_se");
                        break;
                    }
                }
                if (ybl.M0("_sid", i7lVar) >= 0) {
                    K(i7lVar, jLongValue, true);
                } else {
                    int iM0 = ybl.M0("_se", i7lVar);
                    if (iM0 >= 0) {
                        i7lVar.c();
                        ((k7l) i7lVar.t).j0(iM0);
                        d().x.b("Session engagement user property is in the bundle without session ID. appId", k2l.d0(((k7l) e9aVar.b).t()));
                    }
                }
                String strT4 = ((k7l) e9aVar.b).t();
                g().P();
                n0();
                f0l f0lVarG1 = i0().g1(strT4);
                if (f0lVarG1 == null) {
                    d().x.b("Cannot fix consent fields without appInfo. appId", k2l.d0(strT4));
                } else {
                    m(f0lVarG1, i7lVar);
                }
                String strT5 = ((k7l) e9aVar.b).t();
                g().P();
                n0();
                f0l f0lVarG2 = i0().g1(strT5);
                if (f0lVarG2 == null) {
                    d().A.b("Cannot populate ad_campaign_info without appInfo. appId", k2l.d0(strT5));
                } else {
                    n(f0lVarG2, i7lVar);
                }
                o(((k7l) e9aVar.b).t(), i7lVar);
                i7lVar.c();
                ((k7l) i7lVar.t).m0(Long.MAX_VALUE);
                i7lVar.c();
                ((k7l) i7lVar.t).n0(Long.MIN_VALUE);
                for (int i31 = 0; i31 < i7lVar.M(); i31++) {
                    n6l n6lVarN2 = i7lVar.N(i31);
                    if (n6lVarN2.A() < ((k7l) i7lVar.t).c2()) {
                        long jA = n6lVarN2.A();
                        i7lVar.c();
                        ((k7l) i7lVar.t).m0(jA);
                    }
                    if (n6lVarN2.A() > ((k7l) i7lVar.t).e2()) {
                        long jA2 = n6lVarN2.A();
                        i7lVar.c();
                        ((k7l) i7lVar.t).n0(jA2);
                    }
                }
                i7lVar.F();
                lzk lzkVar = lzk.c;
                lzk lzkVarJ = a(((k7l) e9aVar.b).t()).j(lzk.c(100, ((k7l) e9aVar.b).A0()));
                lzk lzkVarM0 = i0().M0(((k7l) e9aVar.b).t());
                i0().L0(((k7l) e9aVar.b).t(), lzkVarJ);
                kzk kzkVar = kzk.u;
                if (!lzkVarJ.i(kzkVar) && lzkVarM0.i(kzkVar)) {
                    i0().U0(((k7l) e9aVar.b).t());
                } else if (lzkVarJ.i(kzkVar) && !lzkVarM0.i(kzkVar)) {
                    i0().V0(((k7l) e9aVar.b).t());
                }
                if (!lzkVarJ.i(kzk.t)) {
                    i7lVar.c();
                    ((k7l) i7lVar.t).C1();
                    i7lVar.c();
                    ((k7l) i7lVar.t).E1();
                    i7lVar.c();
                    ((k7l) i7lVar.t).X0();
                }
                if (!lzkVarJ.i(kzkVar)) {
                    i7lVar.c();
                    ((k7l) i7lVar.t).G1();
                    i7lVar.c();
                    ((k7l) i7lVar.t).e1();
                }
                i7lVar.c();
                ((k7l) i7lVar.t).O1();
                i7lVar.C(k0().e0(i7lVar.o(), i7lVar.L(), Collections.unmodifiableList(((k7l) i7lVar.t).W1()), Long.valueOf(((k7l) i7lVar.t).c2()), Long.valueOf(((k7l) i7lVar.t).e2()), !lzkVarJ.i(kzkVar)));
                if (g0().a0(((k7l) e9aVar.b).t())) {
                    J(i7lVar, e9aVar);
                }
                String strT6 = ((k7l) e9aVar.b).t();
                f0l f0lVarG3 = i0().g1(strT6);
                try {
                    if (f0lVarG3 == null) {
                        d().x.b("Bundling raw events w/o app info. appId", k2l.d0(((k7l) e9aVar.b).t()));
                    } else {
                        f4l f4lVar3 = f0lVarG3.a;
                        if (i7lVar.M() > 0) {
                            n0l n0lVar = f4lVar3.y;
                            f4l.m(n0lVar);
                            n0lVar.P();
                            long j3 = f0lVarG3.i;
                            if (j3 != 0) {
                                i7lVar.h(j3);
                            } else {
                                i7lVar.i();
                            }
                            n0l n0lVar2 = f4lVar3.y;
                            f4l.m(n0lVar2);
                            n0lVar2.P();
                            long j4 = f0lVarG3.h;
                            if (j4 != 0) {
                                j3 = j4;
                            }
                            if (j3 != 0) {
                                i7lVar.T(j3);
                            } else {
                                i7lVar.U();
                            }
                            f0lVarG3.h(i7lVar.M());
                            n0l n0lVar3 = f4lVar3.y;
                            f4l.m(n0lVar3);
                            n0lVar3.P();
                            int i32 = (int) f0lVarG3.F;
                            i7lVar.c();
                            ((k7l) i7lVar.t).l1(i32);
                            n0l n0lVar4 = f4lVar3.y;
                            f4l.m(n0lVar4);
                            n0lVar4.P();
                            i7lVar.w((int) f0lVarG3.g);
                            f0lVarG3.P(((k7l) i7lVar.t).c2());
                            f0lVarG3.Q(((k7l) i7lVar.t).e2());
                            String strY2 = f0lVarG3.y();
                            if (strY2 != null) {
                                i7lVar.x(strY2);
                            } else {
                                i7lVar.y();
                            }
                            i3 = 0;
                            i0().f0(f0lVarG3, false);
                        }
                        if (i7lVar.M() > 0) {
                            f4lVar.getClass();
                            if (g0().j0(((k7l) e9aVar.b).t(), z0l.Q0)) {
                                I(i7lVar);
                            }
                            s4lVarL0 = h0().l0(((k7l) e9aVar.b).t());
                            if (s4lVarL0 == null && s4lVarL0.t()) {
                                long jU = s4lVarL0.u();
                                i7lVar.c();
                                ((k7l) i7lVar.t).V0(jU);
                                j2 = -1;
                            } else if (((k7l) e9aVar.b).I().isEmpty()) {
                                i7lVar.c();
                                j2 = -1;
                                ((k7l) i7lVar.t).V0(-1L);
                            } else {
                                j2 = -1;
                                d().A.b("Did not find measurement config or missing version info. appId", k2l.d0(((k7l) e9aVar.b).t()));
                            }
                            if (z10) {
                                r0 = 1;
                            } else {
                                zC0 = eblVar.c0(strT6);
                                r0 = zC0;
                                if (zC0) {
                                    d().F.b("Marking bundle as sGTM realtime. appId", k2l.d0(strT6));
                                    r0 = zC0;
                                }
                            }
                            d().F.d("Bundling raw events. appId, hasRealtimeData, totalEvents", strT6, Boolean.valueOf((boolean) r0), Integer.valueOf(i7lVar.M()));
                            wzkVarI2 = i0();
                            f4lVar2 = (f4l) wzkVarI2.q;
                            k7lVar = (k7l) i7lVar.e();
                            wzkVarI2.P();
                            wzkVarI2.b0();
                            ual.m(k7lVar.t());
                            if (k7lVar.d2()) {
                                throw new IllegalStateException();
                            }
                            wzkVarI2.n0();
                            f4lVar2.e().getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            jE2 = k7lVar.e2();
                            x0lVar = z0l.b0;
                            if (jE2 >= jCurrentTimeMillis - ((Long) x0lVar.a(null)).longValue() || k7lVar.e2() > ((Long) x0lVar.a(null)).longValue() + jCurrentTimeMillis) {
                                f4lVar2.d().A.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", k2l.d0(k7lVar.t()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(k7lVar.e2()));
                            }
                            try {
                                byte[] bArrK0 = wzkVarI2.t.l0().K0(k7lVar.a());
                                f4lVar2.d().F.b("Saving bundle, size", Integer.valueOf(bArrK0.length));
                                contentValues = new ContentValues();
                                contentValues.put("app_id", k7lVar.t());
                                contentValues.put("bundle_end_timestamp", Long.valueOf(k7lVar.e2()));
                                contentValues.put("data", bArrK0);
                                contentValues.put("has_realtime", Integer.valueOf((int) r0));
                                contentValues.put("events_count", Integer.valueOf(k7lVar.U1()));
                                if (k7lVar.t0()) {
                                    contentValues.put("retry_count", Integer.valueOf(k7lVar.u0()));
                                }
                                try {
                                    if (wzkVarI2.S0().insert("queue", null, contentValues) == j2) {
                                        f4lVar2.d().x.b("Failed to insert bundle (got -1). appId", k2l.d0(k7lVar.t()));
                                    }
                                } catch (SQLiteException e) {
                                    ((f4l) wzkVarI2.q).d().x.c(k2l.d0(k7lVar.t()), e, "Error storing bundle. appId");
                                }
                            } catch (IOException e2) {
                                ((f4l) wzkVarI2.q).d().x.c(k2l.d0(k7lVar.t()), e2, "Data loss. Failed to serialize bundle. appId");
                            }
                        }
                        wzkVarI0 = i0();
                        arrayList = (ArrayList) e9aVar.c;
                        ual.p(arrayList);
                        wzkVarI0.P();
                        wzkVarI0.b0();
                        sb = new StringBuilder("rowid in (");
                        for (i4 = i3; i4 < arrayList.size(); i4++) {
                            if (i4 != 0) {
                                sb.append(',');
                            }
                            sb.append(((Long) arrayList.get(i4)).longValue());
                        }
                        sb.append(')');
                        iDelete = wzkVarI0.S0().delete("raw_events", sb.toString(), null);
                        if (iDelete != arrayList.size()) {
                            ((f4l) wzkVarI0.q).d().x.c(Integer.valueOf(iDelete), Integer.valueOf(arrayList.size()), "Deleted fewer rows from raw events table than expected");
                        }
                        wzkVarI1 = i0();
                        wzkVarI1.S0().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strT6, strT6});
                        i0().Q0();
                        z2 = true;
                    }
                    wzkVarI1.S0().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strT6, strT6});
                } catch (SQLiteException e3) {
                    ((f4l) wzkVarI1.q).d().x.c(k2l.d0(strT6), e3, "Failed to remove unused event metadata. appId");
                }
                i3 = 0;
                if (i7lVar.M() > 0) {
                    f4lVar.getClass();
                    if (g0().j0(((k7l) e9aVar.b).t(), z0l.Q0)) {
                        I(i7lVar);
                    }
                    s4lVarL0 = h0().l0(((k7l) e9aVar.b).t());
                    if (s4lVarL0 == null) {
                        if (((k7l) e9aVar.b).I().isEmpty()) {
                            i7lVar.c();
                            j2 = -1;
                            ((k7l) i7lVar.t).V0(-1L);
                        } else {
                            j2 = -1;
                            d().A.b("Did not find measurement config or missing version info. appId", k2l.d0(((k7l) e9aVar.b).t()));
                        }
                    } else if (((k7l) e9aVar.b).I().isEmpty()) {
                        i7lVar.c();
                        j2 = -1;
                        ((k7l) i7lVar.t).V0(-1L);
                    } else {
                        j2 = -1;
                        d().A.b("Did not find measurement config or missing version info. appId", k2l.d0(((k7l) e9aVar.b).t()));
                    }
                    if (z10) {
                        zC0 = eblVar.c0(strT6);
                        r0 = zC0;
                        if (zC0) {
                            d().F.b("Marking bundle as sGTM realtime. appId", k2l.d0(strT6));
                            r0 = zC0;
                        }
                    } else {
                        r0 = 1;
                    }
                    d().F.d("Bundling raw events. appId, hasRealtimeData, totalEvents", strT6, Boolean.valueOf((boolean) r0), Integer.valueOf(i7lVar.M()));
                    wzkVarI2 = i0();
                    f4lVar2 = (f4l) wzkVarI2.q;
                    k7lVar = (k7l) i7lVar.e();
                    wzkVarI2.P();
                    wzkVarI2.b0();
                    ual.m(k7lVar.t());
                    if (k7lVar.d2()) {
                        throw new IllegalStateException();
                    }
                    wzkVarI2.n0();
                    f4lVar2.e().getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    jE2 = k7lVar.e2();
                    x0lVar = z0l.b0;
                    if (jE2 >= jCurrentTimeMillis - ((Long) x0lVar.a(null)).longValue()) {
                        f4lVar2.d().A.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", k2l.d0(k7lVar.t()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(k7lVar.e2()));
                    } else {
                        f4lVar2.d().A.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", k2l.d0(k7lVar.t()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(k7lVar.e2()));
                    }
                    byte[] bArrK1 = wzkVarI2.t.l0().K0(k7lVar.a());
                    f4lVar2.d().F.b("Saving bundle, size", Integer.valueOf(bArrK1.length));
                    contentValues = new ContentValues();
                    contentValues.put("app_id", k7lVar.t());
                    contentValues.put("bundle_end_timestamp", Long.valueOf(k7lVar.e2()));
                    contentValues.put("data", bArrK1);
                    contentValues.put("has_realtime", Integer.valueOf((int) r0));
                    contentValues.put("events_count", Integer.valueOf(k7lVar.U1()));
                    if (k7lVar.t0()) {
                        contentValues.put("retry_count", Integer.valueOf(k7lVar.u0()));
                    }
                    if (wzkVarI2.S0().insert("queue", null, contentValues) == j2) {
                        f4lVar2.d().x.b("Failed to insert bundle (got -1). appId", k2l.d0(k7lVar.t()));
                    }
                }
                wzkVarI0 = i0();
                arrayList = (ArrayList) e9aVar.c;
                ual.p(arrayList);
                wzkVarI0.P();
                wzkVarI0.b0();
                sb = new StringBuilder("rowid in (");
                while (i4 < arrayList.size()) {
                    if (i4 != 0) {
                        sb.append(',');
                    }
                    sb.append(((Long) arrayList.get(i4)).longValue());
                }
                sb.append(')');
                iDelete = wzkVarI0.S0().delete("raw_events", sb.toString(), null);
                if (iDelete != arrayList.size()) {
                    ((f4l) wzkVarI0.q).d().x.c(Integer.valueOf(iDelete), Integer.valueOf(arrayList.size()), "Deleted fewer rows from raw events table than expected");
                }
                wzkVarI1 = i0();
                i0().Q0();
                z2 = true;
            }
            i0().R0();
            return z2;
        } catch (Throwable th) {
            i0().R0();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0186 A[EDGE_INSN: B:102:0x0186->B:58:0x0186 BREAK  A[LOOP:0: B:38:0x00eb->B:59:0x018f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8 A[Catch: SQLiteException -> 0x01ac, all -> 0x01d4, TRY_ENTER, TryCatch #1 {all -> 0x01d4, blocks: (B:29:0x00ae, B:32:0x00c8, B:34:0x00d3, B:73:0x01b9, B:33:0x00cf), top: B:94:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf A[Catch: SQLiteException -> 0x01ac, all -> 0x01d4, TryCatch #1 {all -> 0x01d4, blocks: (B:29:0x00ae, B:32:0x00c8, B:34:0x00d3, B:73:0x01b9, B:33:0x00cf), top: B:94:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb A[Catch: all -> 0x01a2, SQLiteException -> 0x01a6, LOOP:0: B:38:0x00eb->B:59:0x018f, LOOP_START, PHI: r2 r3
      0x00eb: PHI (r2v9 f0l) = (r2v2 f0l), (r2v22 f0l) binds: [B:37:0x00e9, B:59:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x00eb: PHI (r3v5 long) = (r3v1 long), (r3v7 long) binds: [B:37:0x00e9, B:59:0x018f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01a2, blocks: (B:36:0x00e5, B:38:0x00eb, B:43:0x0103, B:56:0x0180, B:58:0x0186, B:47:0x0123, B:49:0x0152, B:51:0x0159, B:52:0x0167, B:54:0x016d, B:55:0x0177, B:41:0x00fa, B:60:0x0195), top: B:93:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa A[Catch: all -> 0x01a2, SQLiteException -> 0x01a6, TryCatch #0 {all -> 0x01a2, blocks: (B:36:0x00e5, B:38:0x00eb, B:43:0x0103, B:56:0x0180, B:58:0x0186, B:47:0x0123, B:49:0x0152, B:51:0x0159, B:52:0x0167, B:54:0x016d, B:55:0x0177, B:41:0x00fa, B:60:0x0195), top: B:93:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0103 A[Catch: all -> 0x01a2, SQLiteException -> 0x01a6, TRY_LEAVE, TryCatch #0 {all -> 0x01a2, blocks: (B:36:0x00e5, B:38:0x00eb, B:43:0x0103, B:56:0x0180, B:58:0x0186, B:47:0x0123, B:49:0x0152, B:51:0x0159, B:52:0x0167, B:54:0x016d, B:55:0x0177, B:41:0x00fa, B:60:0x0195), top: B:93:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d A[Catch: SQLiteException -> 0x01a0, all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:36:0x00e5, B:38:0x00eb, B:43:0x0103, B:56:0x0180, B:58:0x0186, B:47:0x0123, B:49:0x0152, B:51:0x0159, B:52:0x0167, B:54:0x016d, B:55:0x0177, B:41:0x00fa, B:60:0x0195), top: B:93:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x018f A[LOOP:0: B:38:0x00eb->B:59:0x018f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0195 A[Catch: SQLiteException -> 0x01a0, all -> 0x01a2, TRY_LEAVE, TryCatch #0 {all -> 0x01a2, blocks: (B:36:0x00e5, B:38:0x00eb, B:43:0x0103, B:56:0x0180, B:58:0x0186, B:47:0x0123, B:49:0x0152, B:51:0x0159, B:52:0x0167, B:54:0x016d, B:55:0x0177, B:41:0x00fa, B:60:0x0195), top: B:93:0x00e5 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:88:0x020b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [bbl, wzk] */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r2v23, types: [f0l] */
    /* JADX WARN: Type inference failed for: r3v8, types: [long] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void I(i7l i7lVar) throws Throwable {
        f4l f4lVar;
        ArrayList arrayList;
        ?? r16;
        ?? r17;
        String str;
        List list;
        ?? S0;
        String[] strArr;
        String str2;
        String[] strArr2;
        ?? r18;
        ?? r19;
        ?? r110;
        ?? r111;
        ?? r112;
        List list2;
        boolean zJ0;
        String[] strArr3;
        Cursor cursorQuery;
        f0l f0lVar;
        long j;
        String string;
        String string2;
        String string3;
        l2l l2lVarT;
        g().P();
        String strO = i7lVar.o();
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(strO);
        if (f0lVarG1 != null) {
            e().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            e().getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jG0 = g0().g0(strO, z0l.y0);
            boolean z = jElapsedRealtime - this.I >= jG0;
            n0l n0lVar = f0lVarG1.a.y;
            f4l.m(n0lVar);
            n0lVar.P();
            String str3 = jCurrentTimeMillis - f0lVarG1.J < jG0 ? "" : strO;
            if (!str3.isEmpty()) {
                wzk wzkVar2 = this.u;
                W(wzkVar2);
                f4lVar = (f4l) wzkVar2.q;
                wzkVar2.P();
                wzkVar2.b0();
                arrayList = new ArrayList();
                try {
                    S0 = wzkVar2.S0();
                    if (z || str3.isEmpty()) {
                        strArr = new String[]{str3};
                        str2 = "app_id = ?";
                    } else {
                        strArr = new String[]{str3, ""};
                        str2 = "app_id IN (?, ?)";
                    }
                    strArr2 = strArr;
                    r18 = str2;
                    S0.beginTransaction();
                    Cursor cursor = null;
                    try {
                        try {
                            zJ0 = f4lVar.v.j0(str3, z0l.k1);
                            str = str3;
                            try {
                                if (zJ0) {
                                    strArr3 = new String[]{"signal_name", "metadata", "count", "app_id", "sum"};
                                } else {
                                    strArr3 = new String[]{"signal_name", "metadata", "count", "app_id"};
                                }
                                ?? r113 = strArr3;
                                cursorQuery = S0.query("diagnostic_signals", r113, r18, strArr2, null, null, "rowid", null);
                                try {
                                    try {
                                        try {
                                            if (cursorQuery.moveToFirst()) {
                                                while (true) {
                                                    string = cursorQuery.getString(0);
                                                    if (cursorQuery.isNull(1)) {
                                                        string2 = "";
                                                    } else {
                                                        string2 = cursorQuery.getString(1);
                                                        ual.p(string2);
                                                    }
                                                    if (string == null) {
                                                        k2l k2lVar = f4lVar.x;
                                                        f4l.m(k2lVar);
                                                        k2lVar.x.b("Read null value from diagnostic signals table, ignoring it. appId", k2l.d0(str));
                                                    } else {
                                                        long j2 = cursorQuery.getLong(2);
                                                        string3 = cursorQuery.getString(3);
                                                        l2lVarT = n2l.t();
                                                        l2lVarT.c();
                                                        ((n2l) l2lVarT.t).u(string);
                                                        l2lVarT.c();
                                                        ((n2l) l2lVarT.t).x(j2);
                                                        l2lVarT.c();
                                                        ((n2l) l2lVarT.t).w(string2);
                                                        if (zJ0 && !cursorQuery.isNull(4)) {
                                                            long j3 = cursorQuery.getLong(4);
                                                            l2lVarT.c();
                                                            ((n2l) l2lVarT.t).y(j3);
                                                        }
                                                        if (TextUtils.isEmpty(string3)) {
                                                            l2lVarT.c();
                                                            ((n2l) l2lVarT.t).v();
                                                        }
                                                        arrayList.add((n2l) l2lVarT.e());
                                                    }
                                                    if (!cursorQuery.moveToNext()) {
                                                        break;
                                                    }
                                                    f0lVarG1 = f0lVarG1;
                                                    jCurrentTimeMillis = jCurrentTimeMillis;
                                                }
                                                S0.delete("diagnostic_signals", r18, strArr2);
                                                S0.setTransactionSuccessful();
                                                f0lVar = f0lVarG1;
                                                j = jCurrentTimeMillis;
                                            } else {
                                                f0lVar = f0lVarG1;
                                                j = jCurrentTimeMillis;
                                                S0.setTransactionSuccessful();
                                            }
                                            cursorQuery.close();
                                            list2 = arrayList;
                                            r112 = f0lVar;
                                            r111 = j;
                                        } catch (SQLiteException e) {
                                            e = e;
                                            cursor = cursorQuery;
                                            r19 = r113;
                                            r110 = r18;
                                            k2l k2lVar2 = f4lVar.x;
                                            f4l.m(k2lVar2);
                                            k2lVar2.x.c(k2l.d0(str), e, "Error querying or deleting diagnostic signals. appId");
                                            List list3 = Collections.EMPTY_LIST;
                                            list2 = list3;
                                            r112 = r19;
                                            r111 = r110;
                                            if (cursor != null) {
                                                cursor.close();
                                                list2 = list3;
                                                r112 = r19;
                                                r111 = r110;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        S0.endTransaction();
                                        throw th;
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    r113 = f0lVarG1;
                                    r18 = jCurrentTimeMillis;
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                r19 = f0lVarG1;
                                r110 = jCurrentTimeMillis;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        r19 = f0lVarG1;
                        r110 = jCurrentTimeMillis;
                        str = str3;
                    }
                    S0.endTransaction();
                    list = list2;
                    r16 = r112;
                    r17 = r111;
                } catch (SQLiteException e5) {
                    r16 = f0lVarG1;
                    r17 = jCurrentTimeMillis;
                    str = str3;
                    k2l k2lVar3 = f4lVar.x;
                    f4l.m(k2lVar3);
                    k2lVar3.x.c(k2l.d0(str), e5, "Error opening database for diagnostic signals. appId");
                    list = Collections.EMPTY_LIST;
                }
                if (!list.isEmpty()) {
                    i7lVar.c();
                    ((k7l) i7lVar.t).q1(list);
                }
                if (z) {
                    this.I = jElapsedRealtime;
                }
            } else if (z) {
                z = true;
                wzk wzkVar3 = this.u;
                W(wzkVar3);
                f4lVar = (f4l) wzkVar3.q;
                wzkVar3.P();
                wzkVar3.b0();
                arrayList = new ArrayList();
                S0 = wzkVar3.S0();
                if (z) {
                    strArr = new String[]{str3};
                    str2 = "app_id = ?";
                } else {
                    strArr = new String[]{str3};
                    str2 = "app_id = ?";
                }
                strArr2 = strArr;
                r18 = str2;
                S0.beginTransaction();
                Cursor cursor2 = null;
                zJ0 = f4lVar.v.j0(str3, z0l.k1);
                str = str3;
                if (zJ0) {
                    strArr3 = new String[]{"signal_name", "metadata", "count", "app_id", "sum"};
                } else {
                    strArr3 = new String[]{"signal_name", "metadata", "count", "app_id"};
                }
                ?? r114 = strArr3;
                cursorQuery = S0.query("diagnostic_signals", r114, r18, strArr2, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    while (true) {
                        string = cursorQuery.getString(0);
                        if (cursorQuery.isNull(1)) {
                            string2 = "";
                        } else {
                            string2 = cursorQuery.getString(1);
                            ual.p(string2);
                        }
                        if (string == null) {
                            k2l k2lVar4 = f4lVar.x;
                            f4l.m(k2lVar4);
                            k2lVar4.x.b("Read null value from diagnostic signals table, ignoring it. appId", k2l.d0(str));
                        } else {
                            long j4 = cursorQuery.getLong(2);
                            string3 = cursorQuery.getString(3);
                            l2lVarT = n2l.t();
                            l2lVarT.c();
                            ((n2l) l2lVarT.t).u(string);
                            l2lVarT.c();
                            ((n2l) l2lVarT.t).x(j4);
                            l2lVarT.c();
                            ((n2l) l2lVarT.t).w(string2);
                            if (zJ0) {
                                long j5 = cursorQuery.getLong(4);
                                l2lVarT.c();
                                ((n2l) l2lVarT.t).y(j5);
                            }
                            if (TextUtils.isEmpty(string3)) {
                                l2lVarT.c();
                                ((n2l) l2lVarT.t).v();
                            }
                            arrayList.add((n2l) l2lVarT.e());
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                            break;
                        } else {
                            f0lVarG1 = f0lVarG1;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        }
                    }
                    S0.delete("diagnostic_signals", r18, strArr2);
                    S0.setTransactionSuccessful();
                    f0lVar = f0lVarG1;
                    j = jCurrentTimeMillis;
                } else {
                    f0lVar = f0lVarG1;
                    j = jCurrentTimeMillis;
                    S0.setTransactionSuccessful();
                }
                cursorQuery.close();
                list2 = arrayList;
                r112 = f0lVar;
                r111 = j;
                S0.endTransaction();
                list = list2;
                r16 = r112;
                r17 = r111;
                if (!list.isEmpty()) {
                    i7lVar.c();
                    ((k7l) i7lVar.t).q1(list);
                }
                if (z) {
                    this.I = jElapsedRealtime;
                }
            } else {
                r16 = f0lVarG1;
                r17 = jCurrentTimeMillis;
                str = str3;
            }
            if (str.isEmpty()) {
                return;
            }
            ?? r2 = r16;
            r2.u(r17);
            ?? r0 = this.u;
            W(r0);
            r0.f0(r2, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x015e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0161  */
    /* JADX WARN: Code duplicated, block: B:54:0x0182  */
    /* JADX WARN: Code duplicated, block: B:56:0x018e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0202  */
    /* JADX WARN: Code duplicated, block: B:69:0x0207  */
    /* JADX WARN: Code duplicated, block: B:79:0x022f  */
    /* JADX WARN: Code duplicated, block: B:81:0x023b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0251  */
    /* JADX WARN: Code duplicated, block: B:85:0x0293  */
    /* JADX WARN: Code duplicated, block: B:87:0x0297  */
    /* JADX WARN: Code duplicated, block: B:88:0x029c  */
    /* JADX WARN: Code duplicated, block: B:91:0x02af  */
    /* JADX WARN: Code duplicated, block: B:93:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0310  */
    /* JADX WARN: Code duplicated, block: B:97:0x0313  */
    public final void J(i7l i7lVar, e9a e9aVar) throws Throwable {
        int iIntValue;
        tsk tskVarB;
        v6l v6lVarN0;
        Serializable serializableT0;
        Long l;
        boolean z;
        long j;
        Long l2;
        long jC;
        Long l3;
        Long lValueOf;
        Long lValueOf2;
        Integer num;
        long j2 = 1;
        Long l4 = 1L;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        SecureRandom secureRandomD1 = m0().d1();
        int i = 0;
        while (i < i7lVar.M()) {
            k6l k6lVar = (k6l) i7lVar.N(i).k();
            long j3 = j2;
            if (k6lVar.n().equals("_ep")) {
                l0();
                v6l v6lVarN1 = ybl.n0("_en", (n6l) k6lVar.e());
                String str = (String) (v6lVarN1 == null ? null : ybl.t0(v6lVarN1));
                tsk tskVarY0 = (tsk) map.get(str);
                if (tskVarY0 == null) {
                    wzk wzkVar = this.u;
                    W(wzkVar);
                    String strT = ((k7l) e9aVar.b).t();
                    ual.p(str);
                    tskVarY0 = wzkVar.y0("events", strT, str);
                    if (tskVarY0 != null) {
                        map.put(str, tskVarY0);
                    }
                }
                if (tskVarY0 != null && tskVarY0.i == null) {
                    Long l5 = tskVarY0.j;
                    if (l5 != null && l5.longValue() > j3) {
                        l0();
                        ybl.l0(k6lVar, "_sr", l5);
                    }
                    Boolean bool = tskVarY0.k;
                    if (bool != null && bool.booleanValue()) {
                        l0();
                        ybl.l0(k6lVar, "_efs", l4);
                    }
                    arrayList.add((n6l) k6lVar.e());
                }
                i7lVar.P(i, k6lVar);
            } else {
                c4l c4lVar = this.q;
                W(c4lVar);
                String strT2 = ((k7l) e9aVar.b).t();
                String strB = c4lVar.b(strT2, "measurement.account.time_zone_offset_minutes");
                long j4 = 0;
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        j4 = Long.parseLong(strB);
                    } catch (NumberFormatException e) {
                        k2l k2lVar = ((f4l) c4lVar.q).x;
                        f4l.m(k2lVar);
                        k2lVar.A.c(k2l.d0(strT2), e, "Unable to parse timezone offset. appId");
                    }
                }
                m0();
                long j5 = j4 * 60000;
                long jP = k6lVar.p() + j5;
                Iterator it = ((n6l) k6lVar.e()).v().iterator();
                while (true) {
                    if (it.hasNext()) {
                        v6l v6lVar = (v6l) it.next();
                        if ("_dbg".equals(v6lVar.u())) {
                            if (l4.equals(Long.valueOf(v6lVar.y()))) {
                                iIntValue = 1;
                            }
                            if (iIntValue <= 0) {
                                d().A.c(k6lVar.n(), Integer.valueOf(iIntValue), "Sample rate must be positive. event, rate");
                                arrayList.add((n6l) k6lVar.e());
                                i7lVar.P(i, k6lVar);
                            } else {
                                tskVarB = (tsk) map.get(k6lVar.n());
                                if (tskVarB == null) {
                                    wzk wzkVar2 = this.u;
                                    W(wzkVar2);
                                    tskVarB = wzkVar2.y0("events", ((k7l) e9aVar.b).t(), k6lVar.n());
                                    if (tskVarB == null) {
                                        d().A.c(((k7l) e9aVar.b).t(), k6lVar.n(), "Event being bundled has no eventAggregate. appId, eventName");
                                        tskVarB = new tsk(((k7l) e9aVar.b).t(), k6lVar.n(), 1L, 1L, 1L, k6lVar.p(), 0L, null, null, null, null);
                                    }
                                }
                                l0();
                                v6lVarN0 = ybl.n0("_eid", (n6l) k6lVar.e());
                                if (v6lVarN0 == null) {
                                    serializableT0 = null;
                                } else {
                                    serializableT0 = ybl.t0(v6lVarN0);
                                }
                                l = (Long) serializableT0;
                                if (l != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (iIntValue == 1) {
                                    arrayList.add((n6l) k6lVar.e());
                                    if (z && (tskVarB.i != null || tskVarB.j != null || tskVarB.k != null)) {
                                        map.put(k6lVar.n(), tskVarB.b(null, null, null));
                                    }
                                    i7lVar.P(i, k6lVar);
                                } else {
                                    j = jP / 86400000;
                                    if (secureRandomD1.nextInt(iIntValue) == 0) {
                                        l0();
                                        lValueOf2 = Long.valueOf(iIntValue);
                                        ybl.l0(k6lVar, "_sr", lValueOf2);
                                        arrayList.add((n6l) k6lVar.e());
                                        if (z) {
                                            tskVarB = tskVarB.b(null, lValueOf2, null);
                                        }
                                        map.put(k6lVar.n(), new tsk(tskVarB.a, tskVarB.b, tskVarB.c, tskVarB.d, tskVarB.e, tskVarB.f, k6lVar.p(), Long.valueOf(j), tskVarB.i, tskVarB.j, tskVarB.k));
                                        l3 = l4;
                                    } else {
                                        l2 = tskVarB.h;
                                        if (l2 != null) {
                                            jC = l2.longValue();
                                        } else {
                                            m0();
                                            jC = (((n6l) k6lVar.t).C() + j5) / 86400000;
                                        }
                                        if (jC != j) {
                                            l0();
                                            ybl.l0(k6lVar, "_efs", l4);
                                            l0();
                                            lValueOf = Long.valueOf(iIntValue);
                                            ybl.l0(k6lVar, "_sr", lValueOf);
                                            arrayList.add((n6l) k6lVar.e());
                                            if (z) {
                                                tskVarB = tskVarB.b(null, lValueOf, Boolean.TRUE);
                                            }
                                            l3 = l4;
                                            map.put(k6lVar.n(), new tsk(tskVarB.a, tskVarB.b, tskVarB.c, tskVarB.d, tskVarB.e, tskVarB.f, k6lVar.p(), Long.valueOf(j), tskVarB.i, tskVarB.j, tskVarB.k));
                                        } else {
                                            l3 = l4;
                                            if (z) {
                                                map.put(k6lVar.n(), tskVarB.b(l, null, null));
                                            }
                                        }
                                    }
                                    i7lVar.P(i, k6lVar);
                                }
                                i++;
                                secureRandomD1 = secureRandomD1;
                                l4 = l3;
                                j2 = j3;
                            }
                        }
                    }
                    W(c4lVar);
                    String strT3 = ((k7l) e9aVar.b).t();
                    String strN = k6lVar.n();
                    c4lVar.P();
                    c4lVar.f0(strT3);
                    Map map2 = (Map) c4lVar.B.get(strT3);
                    if (map2 == null || (num = (Integer) map2.get(strN)) == null) {
                        iIntValue = 1;
                    } else {
                        iIntValue = num.intValue();
                    }
                    if (iIntValue <= 0) {
                        d().A.c(k6lVar.n(), Integer.valueOf(iIntValue), "Sample rate must be positive. event, rate");
                        arrayList.add((n6l) k6lVar.e());
                        i7lVar.P(i, k6lVar);
                    } else {
                        tskVarB = (tsk) map.get(k6lVar.n());
                        if (tskVarB == null) {
                            wzk wzkVar3 = this.u;
                            W(wzkVar3);
                            tskVarB = wzkVar3.y0("events", ((k7l) e9aVar.b).t(), k6lVar.n());
                            if (tskVarB == null) {
                                d().A.c(((k7l) e9aVar.b).t(), k6lVar.n(), "Event being bundled has no eventAggregate. appId, eventName");
                                tskVarB = new tsk(((k7l) e9aVar.b).t(), k6lVar.n(), 1L, 1L, 1L, k6lVar.p(), 0L, null, null, null, null);
                            }
                        }
                        l0();
                        v6lVarN0 = ybl.n0("_eid", (n6l) k6lVar.e());
                        if (v6lVarN0 == null) {
                            serializableT0 = null;
                        } else {
                            serializableT0 = ybl.t0(v6lVarN0);
                        }
                        l = (Long) serializableT0;
                        if (l != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iIntValue == 1) {
                            arrayList.add((n6l) k6lVar.e());
                            if (z) {
                                map.put(k6lVar.n(), tskVarB.b(null, null, null));
                            }
                            i7lVar.P(i, k6lVar);
                        } else {
                            j = jP / 86400000;
                            if (secureRandomD1.nextInt(iIntValue) == 0) {
                                l0();
                                lValueOf2 = Long.valueOf(iIntValue);
                                ybl.l0(k6lVar, "_sr", lValueOf2);
                                arrayList.add((n6l) k6lVar.e());
                                if (z) {
                                    tskVarB = tskVarB.b(null, lValueOf2, null);
                                }
                                map.put(k6lVar.n(), new tsk(tskVarB.a, tskVarB.b, tskVarB.c, tskVarB.d, tskVarB.e, tskVarB.f, k6lVar.p(), Long.valueOf(j), tskVarB.i, tskVarB.j, tskVarB.k));
                                l3 = l4;
                            } else {
                                l2 = tskVarB.h;
                                if (l2 != null) {
                                    jC = l2.longValue();
                                } else {
                                    m0();
                                    jC = (((n6l) k6lVar.t).C() + j5) / 86400000;
                                }
                                if (jC != j) {
                                    l0();
                                    ybl.l0(k6lVar, "_efs", l4);
                                    l0();
                                    lValueOf = Long.valueOf(iIntValue);
                                    ybl.l0(k6lVar, "_sr", lValueOf);
                                    arrayList.add((n6l) k6lVar.e());
                                    if (z) {
                                        tskVarB = tskVarB.b(null, lValueOf, Boolean.TRUE);
                                    }
                                    l3 = l4;
                                    map.put(k6lVar.n(), new tsk(tskVarB.a, tskVarB.b, tskVarB.c, tskVarB.d, tskVarB.e, tskVarB.f, k6lVar.p(), Long.valueOf(j), tskVarB.i, tskVarB.j, tskVarB.k));
                                } else {
                                    l3 = l4;
                                    if (z) {
                                        map.put(k6lVar.n(), tskVarB.b(l, null, null));
                                    }
                                }
                            }
                            i7lVar.P(i, k6lVar);
                        }
                        i++;
                        secureRandomD1 = secureRandomD1;
                        l4 = l3;
                        j2 = j3;
                    }
                }
            }
            l3 = l4;
            i++;
            secureRandomD1 = secureRandomD1;
            l4 = l3;
            j2 = j3;
        }
        if (arrayList.size() < i7lVar.M()) {
            i7lVar.c();
            ((k7l) i7lVar.t).f0();
            i7lVar.c();
            ((k7l) i7lVar.t).e0(arrayList);
        }
        for (Map.Entry entry : map.entrySet()) {
            wzk wzkVar4 = this.u;
            W(wzkVar4);
            wzkVar4.z0("events", (tsk) entry.getValue());
        }
    }

    public final void K(i7l i7lVar, long j, boolean z) throws Throwable {
        ccl cclVar;
        String str = true != z ? "_lte" : "_se";
        wzk wzkVar = this.u;
        W(wzkVar);
        ccl cclVarY0 = wzkVar.Y0(i7lVar.o(), str);
        if (cclVarY0 != null) {
            Object obj = cclVarY0.e;
            String strO = i7lVar.o();
            e().getClass();
            cclVar = new ccl(strO, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        } else {
            String strO2 = i7lVar.o();
            e().getClass();
            cclVar = new ccl(strO2, "auto", str, System.currentTimeMillis(), Long.valueOf(j));
        }
        c8l c8lVarC = e8l.C();
        c8lVarC.c();
        ((e8l) c8lVarC.t).E(str);
        e().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c8lVarC.c();
        ((e8l) c8lVarC.t).D(jCurrentTimeMillis);
        Object obj2 = cclVar.e;
        long jLongValue = ((Long) obj2).longValue();
        c8lVarC.c();
        ((e8l) c8lVarC.t).H(jLongValue);
        e8l e8lVar = (e8l) c8lVarC.e();
        int iM0 = ybl.M0(str, i7lVar);
        if (iM0 >= 0) {
            i7lVar.c();
            ((k7l) i7lVar.t).h0(iM0, e8lVar);
        } else {
            i7lVar.c();
            ((k7l) i7lVar.t).i0(e8lVar);
        }
        if (j > 0) {
            wzk wzkVar2 = this.u;
            W(wzkVar2);
            wzkVar2.X0(cclVar);
            d().F.c(true != z ? "lifetime" : "session-scoped", obj2, "Updated engagement user property. scope, value");
        }
    }

    public final boolean L(k6l k6lVar, k6l k6lVar2) {
        ual.k("_e".equals(k6lVar.n()));
        l0();
        v6l v6lVarN0 = ybl.n0("_sc", (n6l) k6lVar.e());
        String strW = v6lVarN0 == null ? null : v6lVarN0.w();
        l0();
        v6l v6lVarN1 = ybl.n0("_pc", (n6l) k6lVar2.e());
        String strW2 = v6lVarN1 != null ? v6lVarN1.w() : null;
        if (strW2 == null || !strW2.equals(strW)) {
            return false;
        }
        ual.k("_e".equals(k6lVar.n()));
        l0();
        v6l v6lVarN2 = ybl.n0("_et", (n6l) k6lVar.e());
        if (v6lVarN2 == null || !v6lVarN2.x() || v6lVarN2.y() <= 0) {
            return true;
        }
        long jY = v6lVarN2.y();
        l0();
        v6l v6lVarN3 = ybl.n0("_et", (n6l) k6lVar2.e());
        if (v6lVarN3 != null && v6lVarN3.y() > 0) {
            jY += v6lVarN3.y();
        }
        l0();
        ybl.l0(k6lVar2, "_et", Long.valueOf(jY));
        l0();
        ybl.l0(k6lVar, "_fr", 1L);
        return true;
    }

    public final void M(k6l k6lVar, String str, String str2) {
        ArrayList arrayList = new ArrayList(k6lVar.h());
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((v6l) arrayList.get(i)).u())) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        double dC = k6lVar.j(i).C() * 1000000.0d;
        if (dC == 0.0d) {
            dC = k6lVar.j(i).y() * 1000000.0d;
        }
        if (dC > 9.223372036854776E18d || dC < -9.223372036854776E18d) {
            d().A.c(k2l.d0(str2), Double.valueOf(dC), lra.p("Data lost. Purchase ", str, " is too big. appId"));
            return;
        }
        k6lVar.m(i);
        t6l t6lVarF = v6l.F();
        t6lVarF.h(str);
        t6lVarF.j(Math.round(dC));
        k6lVar.k((v6l) t6lVarF.e());
    }

    public final boolean N() {
        g().P();
        n0();
        wzk wzkVar = this.u;
        W(wzkVar);
        if (wzkVar.u0("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        wzk wzkVar2 = this.u;
        W(wzkVar2);
        return !TextUtils.isEmpty(wzkVar2.m0());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0332  */
    public final void O() {
        boolean z;
        long jMax;
        long jMax2;
        int iIntValue;
        g().P();
        n0();
        if (this.H > 0) {
            e().getClass();
            long jAbs = 3600000 - Math.abs(SystemClock.elapsedRealtime() - this.H);
            if (jAbs > 0) {
                d().F.b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                j0().a();
                j2l j2lVar = this.w;
                W(j2lVar);
                j2lVar.e0();
                return;
            }
            this.H = 0L;
        }
        if (!this.E.i() || !N()) {
            d().F.a("Nothing to upload or uploading impossible");
            j0().a();
            j2l j2lVar2 = this.w;
            W(j2lVar2);
            j2lVar2.e0();
            return;
        }
        e().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        g0();
        long jMax3 = Math.max(0L, ((Long) z0l.Y.a(null)).longValue());
        wzk wzkVar = this.u;
        W(wzkVar);
        if (wzkVar.u0("select count(1) > 0 from raw_events where realtime = 1", null) == 0) {
            wzk wzkVar2 = this.u;
            W(wzkVar2);
            if (wzkVar2.u0("select count(1) > 0 from queue where has_realtime = 1", null) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        if (z) {
            String strD0 = g0().d0("debug.firebase.analytics.app");
            if (TextUtils.isEmpty(strD0) || ".none.".equals(strD0)) {
                g0();
                jMax = Math.max(0L, ((Long) z0l.S.a(null)).longValue());
            } else {
                g0();
                jMax = Math.max(0L, ((Long) z0l.T.a(null)).longValue());
            }
        } else {
            g0();
            jMax = Math.max(0L, ((Long) z0l.R.a(null)).longValue());
        }
        long jA = this.A.z.a();
        long jA2 = this.A.A.a();
        wzk wzkVar3 = this.u;
        W(wzkVar3);
        long jV0 = wzkVar3.v0("select max(bundle_end_timestamp) from queue", null, 0L);
        wzk wzkVar4 = this.u;
        W(wzkVar4);
        long jMax4 = Math.max(jV0, wzkVar4.v0("select max(timestamp) from raw_events", null, 0L));
        ybl yblVar = this.y;
        if (jMax4 == 0) {
            jMax2 = 0;
            break;
        }
        long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
        long jAbs3 = jCurrentTimeMillis - Math.abs(jA - jCurrentTimeMillis);
        long jAbs4 = jCurrentTimeMillis - Math.abs(jA2 - jCurrentTimeMillis);
        jMax2 = jMax3 + jAbs2;
        long jMax5 = Math.max(jAbs3, jAbs4);
        if (z && jMax5 > 0) {
            jMax2 = Math.min(jAbs2, jMax5) + jMax;
        }
        W(yblVar);
        if (!yblVar.I0(jMax5, jMax)) {
            jMax2 = jMax5 + jMax;
        }
        if (jAbs4 != 0 && jAbs4 >= jAbs2) {
            int i = 0;
            while (true) {
                g0();
                if (i >= Math.min(20, Math.max(0, ((Integer) z0l.a0.a(null)).intValue()))) {
                    jMax2 = 0;
                    break;
                }
                g0();
                jMax2 += Math.max(0L, ((Long) z0l.Z.a(null)).longValue()) * (1 << i);
                if (jMax2 > jAbs4) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (jMax2 == 0) {
            d().F.a("Next upload time is 0");
            j0().a();
            j2l j2lVar3 = this.w;
            W(j2lVar3);
            j2lVar3.e0();
            return;
        }
        u2l u2lVar = this.t;
        W(u2lVar);
        if (!u2lVar.e0()) {
            d().F.a("No network");
            z2l z2lVarJ0 = j0();
            sbl sblVar = z2lVarJ0.a;
            sblVar.n0();
            sblVar.g().P();
            if (!z2lVarJ0.b) {
                sblVar.E.q.registerReceiver(z2lVarJ0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                u2l u2lVar2 = sblVar.t;
                W(u2lVar2);
                z2lVarJ0.c = u2lVar2.e0();
                sblVar.d().F.b("Registering connectivity change receiver. Network connected", Boolean.valueOf(z2lVarJ0.c));
                z2lVarJ0.b = true;
            }
            j2l j2lVar4 = this.w;
            W(j2lVar4);
            j2lVar4.e0();
            return;
        }
        long jA3 = this.A.y.a();
        g0();
        long jMax6 = Math.max(0L, ((Long) z0l.Q.a(null)).longValue());
        W(yblVar);
        if (!yblVar.I0(jA3, jMax6)) {
            jMax2 = Math.max(jMax2, jA3 + jMax6);
        }
        j0().a();
        e().getClass();
        long jCurrentTimeMillis2 = jMax2 - System.currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            g0();
            jCurrentTimeMillis2 = Math.max(0L, ((Long) z0l.U.a(null)).longValue());
            e3l e3lVar = this.A.z;
            e().getClass();
            e3lVar.b(System.currentTimeMillis());
        }
        d().F.b("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        j2l j2lVar5 = this.w;
        W(j2lVar5);
        sbl sblVar2 = j2lVar5.t;
        j2lVar5.b0();
        f4l f4lVar = (f4l) j2lVar5.q;
        f4lVar.getClass();
        k2l k2lVar = f4lVar.x;
        Context context = f4lVar.q;
        if (!gcl.a1(context)) {
            f4l.m(k2lVar);
            k2lVar.E.a("Receiver not registered/enabled");
        }
        if (!gcl.w0(context)) {
            f4l.m(k2lVar);
            k2lVar.E.a("Service not registered/enabled");
        }
        j2lVar5.e0();
        f4l.m(k2lVar);
        k2lVar.F.b("Scheduling upload, millis", Long.valueOf(jCurrentTimeMillis2));
        f4lVar.C.getClass();
        SystemClock.elapsedRealtime();
        if (jCurrentTimeMillis2 < zrk.c0()) {
            a0l a0lVar = j2lVar5.w;
            byte b = 2;
            if (a0lVar == null) {
                a0lVar = new a0l(j2lVar5, sblVar2.E, b);
                j2lVar5.w = a0lVar;
            }
            if (!a0lVar.c()) {
                a0l a0lVar2 = j2lVar5.w;
                if (a0lVar2 == null) {
                    a0lVar2 = new a0l(j2lVar5, sblVar2.E, b);
                    j2lVar5.w = a0lVar2;
                }
                a0lVar2.b(jCurrentTimeMillis2);
            }
        }
        ComponentName componentName = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iF0 = j2lVar5.f0();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder(iF0, componentName).setMinimumLatency(jCurrentTimeMillis2).setOverrideDeadline(jCurrentTimeMillis2 << 1).setExtras(persistableBundle).build();
        Method method = xuk.a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.getClass();
        Method method2 = xuk.a;
        if (method2 == null || context.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") != 0) {
            jobScheduler.schedule(jobInfoBuild);
            return;
        }
        Method method3 = xuk.b;
        if (method3 != null) {
            try {
                Integer num = (Integer) method3.invoke(UserHandle.class, null);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            } catch (IllegalAccessException | InvocationTargetException e) {
                if (Log.isLoggable("JobSchedulerCompat", 6)) {
                    Log.e("JobSchedulerCompat", "myUserId invocation illegal", e);
                }
            }
        } else {
            iIntValue = 0;
        }
        try {
        } catch (IllegalAccessException | InvocationTargetException e2) {
            Log.e("UploadAlarm", "error calling scheduleAsPackage", e2);
            jobScheduler.schedule(jobInfoBuild);
        }
    }

    public final void P() {
        g().P();
        if (this.M || this.N || this.O) {
            d().F.d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.M), Boolean.valueOf(this.N), Boolean.valueOf(this.O));
            return;
        }
        d().F.a("Stopping uploading service(s)");
        ArrayList arrayList = this.J;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ArrayList arrayList2 = this.J;
        ual.p(arrayList2);
        arrayList2.clear();
    }

    public final Boolean Q(f0l f0lVar) {
        try {
            long jT = f0lVar.T();
            f4l f4lVar = this.E;
            if (jT != -2147483648L) {
                if (f0lVar.T() == ufk.a(f4lVar.q).a(0, f0lVar.H()).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = ufk.a(f4lVar.q).a(0, f0lVar.H()).versionName;
                String strR = f0lVar.R();
                if (strR != null && strR.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final vel R(String str) throws Throwable {
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(str);
        if (f0lVarG1 != null) {
            f4l f4lVar = f0lVarG1.a;
            if (!TextUtils.isEmpty(f0lVarG1.R())) {
                Boolean boolQ = Q(f0lVarG1);
                if (boolQ != null && !boolQ.booleanValue()) {
                    d().x.b("App version does not match; dropping. appId", k2l.d0(str));
                    return null;
                }
                String strK = f0lVarG1.K();
                String strR = f0lVarG1.R();
                long jT = f0lVarG1.T();
                n0l n0lVar = f4lVar.y;
                f4l.m(n0lVar);
                n0lVar.P();
                String str2 = f0lVarG1.l;
                n0l n0lVar2 = f4lVar.y;
                f4l.m(n0lVar2);
                n0lVar2.P();
                long j = f0lVarG1.m;
                n0l n0lVar3 = f4lVar.y;
                f4l.m(n0lVar3);
                n0lVar3.P();
                long j2 = f0lVarG1.n;
                n0l n0lVar4 = f4lVar.y;
                f4l.m(n0lVar4);
                n0lVar4.P();
                boolean z = f0lVarG1.o;
                String strN = f0lVarG1.N();
                n0l n0lVar5 = f4lVar.y;
                f4l.m(n0lVar5);
                n0lVar5.P();
                boolean z2 = f0lVarG1.p;
                Boolean boolA = f0lVarG1.A();
                long jB = f0lVarG1.b();
                n0l n0lVar6 = f4lVar.y;
                f4l.m(n0lVar6);
                n0lVar6.P();
                ArrayList arrayList = f0lVarG1.s;
                String strG = a(str).g();
                boolean zC = f0lVarG1.C();
                n0l n0lVar7 = f4lVar.y;
                f4l.m(n0lVar7);
                n0lVar7.P();
                long j3 = f0lVarG1.v;
                int i = a(str).b;
                String str3 = q0(str).b;
                n0l n0lVar8 = f4lVar.y;
                f4l.m(n0lVar8);
                n0lVar8.P();
                int i2 = f0lVarG1.x;
                n0l n0lVar9 = f4lVar.y;
                f4l.m(n0lVar9);
                n0lVar9.P();
                long j4 = f0lVarG1.B;
                String strG2 = f0lVarG1.G();
                String strS = f0lVarG1.s();
                int iT = f0lVarG1.t();
                n0l n0lVar10 = f4lVar.y;
                f4l.m(n0lVar10);
                n0lVar10.P();
                long j5 = f0lVarG1.K;
                n0l n0lVar11 = f4lVar.y;
                f4l.m(n0lVar11);
                n0lVar11.P();
                boolean z3 = f0lVarG1.L;
                n0l n0lVar12 = f4lVar.y;
                f4l.m(n0lVar12);
                n0lVar12.P();
                return new vel(str, strK, strR, jT, str2, j, j2, (String) null, z, false, strN, 0L, 0, z2, false, boolA, jB, (List) arrayList, strG, "", (String) null, zC, j3, i, str3, i2, j4, strG2, strS, 0L, iT, 0L, j5, z3, f0lVarG1.M);
            }
        }
        d().E.b("No app data available; dropping", str);
        return null;
    }

    public final boolean S(String str, String str2) throws Throwable {
        wzk wzkVar = this.u;
        W(wzkVar);
        tsk tskVarY0 = wzkVar.y0("events", str, str2);
        return tskVarY0 == null || tskVarY0.c < 1;
    }

    public final void T(int i, int i2, String str, String str2) throws Throwable {
        g().P();
        if (i > 0) {
            if (g0().j0(null, z0l.S0)) {
                i0l i0lVar = this.C;
                i0lVar.a(i, str, "bundles_count_scheduled_for_upload", str2);
                if (i2 > 0) {
                    i0lVar.a(i2, str, "events_count_scheduled_for_upload", str2);
                    return;
                }
                return;
            }
            wzk wzkVar = this.u;
            W(wzkVar);
            wzkVar.K0(i, 0L, str, "bundles_count_scheduled_for_upload", str2);
            if (i2 > 0) {
                wzk wzkVar2 = this.u;
                W(wzkVar2);
                wzkVar2.K0(i2, 0L, str, "events_count_scheduled_for_upload", str2);
            }
        }
    }

    public final void X() {
        g().P();
        n0();
        if (this.G) {
            return;
        }
        this.G = true;
        g().P();
        FileLock fileLock = this.P;
        f4l f4lVar = this.E;
        if (fileLock == null || !fileLock.isValid()) {
            zrk zrkVar = ((f4l) this.u.q).v;
            try {
                FileChannel channel = new RandomAccessFile(new File(new File(f4lVar.q.getFilesDir(), "google_app_measurement.db").getPath()), "rw").getChannel();
                this.Q = channel;
                FileLock fileLockTryLock = channel.tryLock();
                this.P = fileLockTryLock;
                if (fileLockTryLock == null) {
                    d().x.a("Storage concurrent data access panic");
                    return;
                }
                d().F.a("Storage concurrent access okay");
            } catch (FileNotFoundException e) {
                d().x.b("Failed to acquire storage lock", e);
                return;
            } catch (IOException e2) {
                d().x.b("Failed to access storage lock file", e2);
                return;
            } catch (OverlappingFileLockException e3) {
                d().A.b("Storage lock already acquired", e3);
                return;
            }
        } else {
            d().F.a("Storage concurrent access okay");
        }
        FileChannel fileChannel = this.Q;
        g().P();
        int i = 0;
        if (fileChannel == null || !fileChannel.isOpen()) {
            d().x.a("Bad channel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i2 = fileChannel.read(byteBufferAllocate);
                if (i2 == 4) {
                    byteBufferAllocate.flip();
                    i = byteBufferAllocate.getInt();
                } else if (i2 != -1) {
                    d().A.b("Unexpected data length. Bytes read", Integer.valueOf(i2));
                }
            } catch (IOException e4) {
                d().x.b("Failed to read from channel", e4);
            }
        }
        p1l p1lVarQ = f4lVar.q();
        p1lVarQ.a0();
        int i3 = p1lVarQ.w;
        g().P();
        if (i > i3) {
            d().x.c(Integer.valueOf(i), Integer.valueOf(i3), "Panic: can't downgrade version. Previous, current version");
            return;
        }
        if (i < i3) {
            FileChannel fileChannel2 = this.Q;
            g().P();
            if (fileChannel2 == null || !fileChannel2.isOpen()) {
                d().x.a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.putInt(i3);
                byteBufferAllocate2.flip();
                try {
                    fileChannel2.truncate(0L);
                    fileChannel2.write(byteBufferAllocate2);
                    fileChannel2.force(true);
                    if (fileChannel2.size() != 4) {
                        d().x.b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                    }
                    d().F.c(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgraded. Previous, current version");
                    return;
                } catch (IOException e5) {
                    d().x.b("Failed to write to channel", e5);
                }
            }
            d().x.c(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgrade failed. Previous, current version");
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f9  */
    public final void Y(acl aclVar, vel velVar) throws Throwable {
        tsk tskVarY0;
        long jLongValue;
        g().P();
        n0();
        boolean zV = V(velVar);
        String str = velVar.q;
        if (zV) {
            if (!velVar.z) {
                e0(velVar);
                return;
            }
            gcl gclVarM0 = m0();
            String str2 = aclVar.t;
            int iO1 = gclVarM0.o1(str2);
            vmb vmbVar = this.c0;
            if (iO1 != 0) {
                m0();
                g0();
                String strJ0 = gcl.j0(24, str2, true);
                int length = str2 != null ? str2.length() : 0;
                m0();
                gcl.t0(vmbVar, velVar.q, iO1, "_ev", strJ0, length);
                return;
            }
            int iQ0 = m0().q0(str2, aclVar.d());
            if (iQ0 != 0) {
                m0();
                g0();
                String strJ1 = gcl.j0(24, str2, true);
                Object objD = aclVar.d();
                int length2 = (objD == null || !((objD instanceof String) || (objD instanceof CharSequence))) ? 0 : objD.toString().length();
                m0();
                gcl.t0(vmbVar, velVar.q, iQ0, "_ev", strJ1, length2);
                return;
            }
            Object objR0 = m0().r0(str2, aclVar.d());
            if (objR0 != null) {
                String str3 = "_sid";
                if ("_sid".equals(str2)) {
                    long j = aclVar.u;
                    String str4 = aclVar.x;
                    ual.p(str);
                    wzk wzkVar = this.u;
                    W(wzkVar);
                    ccl cclVarY0 = wzkVar.Y0(str, "_sno");
                    if (cclVarY0 != null) {
                        Object obj = cclVarY0.e;
                        if (obj instanceof Long) {
                            jLongValue = ((Long) obj).longValue();
                        } else {
                            d().A.b("Retrieved last session number from database does not contain a valid (long) value", obj);
                            wzk wzkVar2 = this.u;
                            W(wzkVar2);
                            tskVarY0 = wzkVar2.y0("events", str, "_s");
                            if (tskVarY0 != null) {
                                h2l h2lVar = d().F;
                                long j2 = tskVarY0.c;
                                h2lVar.b("Backfill the session number. Last used session number", Long.valueOf(j2));
                                jLongValue = j2;
                            } else {
                                jLongValue = 0;
                            }
                        }
                    } else {
                        wzk wzkVar3 = this.u;
                        W(wzkVar3);
                        tskVarY0 = wzkVar3.y0("events", str, "_s");
                        if (tskVarY0 != null) {
                            h2l h2lVar2 = d().F;
                            long j3 = tskVarY0.c;
                            h2lVar2.b("Backfill the session number. Last used session number", Long.valueOf(j3));
                            jLongValue = j3;
                        } else {
                            jLongValue = 0;
                        }
                    }
                    Y(new acl(j, Long.valueOf(jLongValue + 1), "_sno", str4), velVar);
                } else {
                    str3 = "_sid";
                }
                ual.p(str);
                String str5 = aclVar.x;
                ual.p(str5);
                ccl cclVar = new ccl(str, str5, str2, aclVar.u, objR0);
                h2l h2lVar3 = d().F;
                f4l f4lVar = this.E;
                r1l r1lVar = f4lVar.B;
                String str6 = cclVar.c;
                h2lVar3.c(r1lVar.c(str6), objR0, "Setting user property");
                wzk wzkVar4 = this.u;
                W(wzkVar4);
                wzkVar4.P0();
                try {
                    boolean zEquals = "_id".equals(str6);
                    Object obj2 = cclVar.e;
                    if (zEquals) {
                        wzk wzkVar5 = this.u;
                        W(wzkVar5);
                        ccl cclVarY1 = wzkVar5.Y0(str, "_id");
                        if (cclVarY1 != null && !obj2.equals(cclVarY1.e)) {
                            wzk wzkVar6 = this.u;
                            W(wzkVar6);
                            wzkVar6.W0(str, "_lair");
                        }
                    }
                    e0(velVar);
                    wzk wzkVar7 = this.u;
                    W(wzkVar7);
                    boolean zX0 = wzkVar7.X0(cclVar);
                    if (str3.equals(str2)) {
                        ybl yblVar = this.y;
                        W(yblVar);
                        String str7 = velVar.M;
                        long jJ0 = TextUtils.isEmpty(str7) ? 0L : yblVar.J0(str7.getBytes(StandardCharsets.UTF_8));
                        wzk wzkVar8 = this.u;
                        W(wzkVar8);
                        f0l f0lVarG1 = wzkVar8.g1(str);
                        if (f0lVarG1 != null) {
                            f0lVarG1.E(jJ0);
                            if (f0lVarG1.o()) {
                                wzk wzkVar9 = this.u;
                                W(wzkVar9);
                                wzkVar9.f0(f0lVarG1, false);
                            }
                        }
                    }
                    wzk wzkVar10 = this.u;
                    W(wzkVar10);
                    wzkVar10.Q0();
                    if (!zX0) {
                        d().x.c(f4lVar.B.c(str6), obj2, "Too many unique user properties are set. Ignoring user property");
                        m0();
                        gcl.t0(vmbVar, str, 9, null, null, 0);
                    }
                } finally {
                    wzk wzkVar11 = this.u;
                    W(wzkVar11);
                    wzkVar11.R0();
                }
            }
        }
    }

    public final void Z(String str, vel velVar) throws Throwable {
        g().P();
        n0();
        boolean zV = V(velVar);
        String str2 = velVar.q;
        if (zV) {
            if (!velVar.z) {
                e0(velVar);
                return;
            }
            Boolean boolF0 = f0(velVar);
            if ("_npa".equals(str) && boolF0 != null) {
                d().E.a("Falling back to manifest metadata value for ad personalization");
                e().getClass();
                Y(new acl(System.currentTimeMillis(), Long.valueOf(true != boolF0.booleanValue() ? 0L : 1L), "_npa", "auto"), velVar);
                return;
            }
            h2l h2lVar = d().E;
            f4l f4lVar = this.E;
            h2lVar.b("Removing user property", f4lVar.B.c(str));
            wzk wzkVar = this.u;
            W(wzkVar);
            wzkVar.P0();
            try {
                e0(velVar);
                if ("_id".equals(str)) {
                    wzk wzkVar2 = this.u;
                    W(wzkVar2);
                    ual.p(str2);
                    wzkVar2.W0(str2, "_lair");
                }
                wzk wzkVar3 = this.u;
                W(wzkVar3);
                ual.p(str2);
                wzkVar3.W0(str2, str);
                wzk wzkVar4 = this.u;
                W(wzkVar4);
                wzkVar4.Q0();
                d().E.b("User property removed", f4lVar.B.c(str));
            } finally {
                wzk wzkVar5 = this.u;
                W(wzkVar5);
                wzkVar5.R0();
            }
        }
    }

    public final lzk a(String str) throws Throwable {
        lzk lzkVar = lzk.c;
        g().P();
        n0();
        HashMap map = this.U;
        lzk lzkVarI0 = (lzk) map.get(str);
        if (lzkVarI0 == null) {
            wzk wzkVar = this.u;
            W(wzkVar);
            lzkVarI0 = wzkVar.I0(str);
            if (lzkVarI0 == null) {
                lzkVarI0 = lzk.c;
            }
            g().P();
            n0();
            map.put(str, lzkVarI0);
            wzk wzkVar2 = this.u;
            W(wzkVar2);
            wzkVar2.J0(str, lzkVarI0);
        }
        return lzkVarI0;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0283 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02c1 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02da A[Catch: all -> 0x0456, TRY_LEAVE, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0310 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0318 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0320  */
    /* JADX WARN: Code duplicated, block: B:124:0x0324 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x032d  */
    /* JADX WARN: Code duplicated, block: B:126:0x032f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0336  */
    /* JADX WARN: Code duplicated, block: B:130:0x0339  */
    /* JADX WARN: Code duplicated, block: B:133:0x034c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0375 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x037a A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0380  */
    /* JADX WARN: Code duplicated, block: B:145:0x0388 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0391 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x03bf A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x03f3 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x041e A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0425 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x02f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0120 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x012a A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0134 A[Catch: all -> 0x0456, TRY_ENTER, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0141 A[Catch: all -> 0x0456, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x014f A[Catch: all -> 0x0456, TRY_LEAVE, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0168 A[Catch: all -> 0x0456, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0456, blocks: (B:26:0x00bc, B:28:0x00cc, B:45:0x0113, B:47:0x0120, B:49:0x012d, B:52:0x0134, B:55:0x014f, B:58:0x0168, B:61:0x018c, B:63:0x0192, B:65:0x01a8, B:105:0x0296, B:107:0x02c1, B:108:0x02c4, B:110:0x02da, B:148:0x0391, B:149:0x0394, B:157:0x0445, B:113:0x02f1, B:118:0x0310, B:120:0x0318, B:124:0x0324, B:127:0x0330, B:131:0x033b, B:134:0x034e, B:139:0x0375, B:141:0x037a, B:143:0x0382, B:145:0x0388, B:137:0x0363, B:116:0x02fe, B:66:0x01b3, B:68:0x01dd, B:71:0x01ee, B:73:0x01f5, B:75:0x01fb, B:77:0x0207, B:79:0x020f, B:81:0x0215, B:83:0x021b, B:84:0x0220, B:86:0x0232, B:88:0x0238, B:92:0x0246, B:100:0x0252, B:101:0x0263, B:103:0x0273, B:104:0x0283, B:150:0x03bf, B:152:0x03f3, B:153:0x03f6, B:154:0x041e, B:156:0x0425, B:53:0x0141, B:48:0x012a, B:33:0x00df, B:37:0x00ef, B:39:0x00fe, B:41:0x0108, B:44:0x0110), top: B:163:0x00bc, inners: #1, #4 }] */
    public final void a0(vel velVar) throws Throwable {
        long jElapsedRealtime;
        long j;
        int i;
        long j2;
        long j3;
        tsk tskVarY0;
        boolean z;
        long j4;
        long j5;
        Bundle bundle;
        long j6;
        f4l f4lVar;
        String str;
        String str2;
        int i2;
        Bundle bundle2;
        long j7;
        long jR0;
        f4l f4lVar2;
        PackageInfo packageInfoA;
        vel velVar2;
        ApplicationInfo applicationInfo;
        long j8;
        long j9;
        int i3;
        long j10;
        long j11;
        f4l f4lVar3 = this.E;
        g().P();
        n0();
        ual.p(velVar);
        boolean z2 = velVar.G;
        String str3 = velVar.q;
        ual.m(str3);
        if (V(velVar)) {
            wzk wzkVar = this.u;
            W(wzkVar);
            f0l f0lVarG1 = wzkVar.g1(str3);
            if (f0lVarG1 != null && TextUtils.isEmpty(f0lVarG1.K()) && !TextUtils.isEmpty(velVar.t)) {
                f0lVarG1.f(0L);
                wzk wzkVar2 = this.u;
                W(wzkVar2);
                wzkVar2.f0(f0lVarG1, false);
                c4l c4lVar = this.q;
                W(c4lVar);
                c4lVar.P();
                c4lVar.A.remove(str3);
            }
            if (!velVar.z) {
                e0(velVar);
                return;
            }
            long j12 = velVar.D;
            long j13 = velVar.X;
            if (j12 == 0) {
                e().getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                e().getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime();
                j = jCurrentTimeMillis;
            } else {
                jElapsedRealtime = j13;
                j = j12;
            }
            int i4 = velVar.E;
            if (i4 == 0 || i4 == 1) {
                i = i4;
            } else {
                d().A.c(k2l.d0(str3), Integer.valueOf(i4), "Incorrect app type, assuming installed app. appId, appType");
                i = 0;
            }
            wzk wzkVar3 = this.u;
            W(wzkVar3);
            wzkVar3.P0();
            try {
                wzk wzkVar4 = this.u;
                W(wzkVar4);
                ccl cclVarY0 = wzkVar4.Y0(str3, "_npa");
                Boolean boolF0 = f0(velVar);
                if (cclVarY0 != null) {
                    j2 = 1;
                    if (!"auto".equals(cclVarY0.b)) {
                        j3 = j;
                    }
                    if (g0().j0(null, z0l.N0)) {
                        d0(velVar, velVar.V);
                        j3 = j3;
                    } else {
                        d0(velVar, j3);
                    }
                    e0(velVar);
                    if (i == 0) {
                        wzk wzkVar5 = this.u;
                        W(wzkVar5);
                        tskVarY0 = wzkVar5.y0("events", str3, "_f");
                        z = false;
                    } else {
                        wzk wzkVar6 = this.u;
                        W(wzkVar6);
                        tskVarY0 = wzkVar6.y0("events", str3, "_v");
                        z = true;
                    }
                    if (tskVarY0 == null) {
                        j5 = ((j3 / 3600000) + j2) * 3600000;
                        if (z) {
                            Long lValueOf = Long.valueOf(j5);
                            long j14 = j3;
                            Y(new acl(j14, lValueOf, "_fvt", "auto"), velVar);
                            g().P();
                            n0();
                            bundle = new Bundle();
                            bundle.putLong("_c", 1L);
                            bundle.putLong("_r", 1L);
                            bundle.putLong("_et", 1L);
                            if (z2) {
                                bundle.putLong("_dac", 1L);
                            }
                            e().getClass();
                            bundle.putLong("_elt", System.currentTimeMillis());
                            i(new itk("_v", new wsk(bundle), "auto", j14, jElapsedRealtime), velVar);
                        } else {
                            Long lValueOf2 = Long.valueOf(j5);
                            j6 = j3;
                            Y(new acl(j6, lValueOf2, "_fot", "auto"), velVar);
                            g().P();
                            l3l l3lVar = this.D;
                            ual.p(l3lVar);
                            f4lVar = l3lVar.q;
                            if (str3 != null || str3.isEmpty()) {
                                f4lVar3 = f4lVar3;
                                str = "_elt";
                                str2 = "_dac";
                                i2 = 1;
                                k2l k2lVar = f4lVar.x;
                                f4l.m(k2lVar);
                                k2lVar.B.a("Install Referrer Reporter was called with invalid app package name");
                            } else {
                                n0l n0lVar = f4lVar.y;
                                k2l k2lVar2 = f4lVar.x;
                                str = "_elt";
                                Context context = f4lVar.q;
                                f4l.m(n0lVar);
                                n0lVar.P();
                                if (l3lVar.b()) {
                                    h37 h37Var = new h37(l3lVar, str3);
                                    n0l n0lVar2 = f4lVar.y;
                                    f4l.m(n0lVar2);
                                    n0lVar2.P();
                                    Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                    intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                    PackageManager packageManager = context.getPackageManager();
                                    if (packageManager == null) {
                                        f4l.m(k2lVar2);
                                        k2lVar2.B.a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                    } else {
                                        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                            f4lVar3 = f4lVar3;
                                            str2 = "_dac";
                                            i2 = 1;
                                            f4l.m(k2lVar2);
                                            k2lVar2.D.a("Play Service for fetching Install Referrer is unavailable on device");
                                        } else {
                                            str2 = "_dac";
                                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                            if (serviceInfo != null) {
                                                f4lVar3 = f4lVar3;
                                                String str4 = serviceInfo.packageName;
                                                if (serviceInfo.name != null && "com.android.vending".equals(str4) && l3lVar.b()) {
                                                    try {
                                                        try {
                                                            boolean zC = d53.a().c(context, context.getClass().getName(), new Intent(intent), h37Var, 1, null);
                                                            i2 = 1;
                                                            try {
                                                                f4l.m(k2lVar2);
                                                                k2lVar2.F.b("Install Referrer Service is", zC ? "available" : "not available");
                                                            } catch (RuntimeException e) {
                                                                e = e;
                                                                k2l k2lVar3 = f4lVar.x;
                                                                f4l.m(k2lVar3);
                                                                k2lVar3.x.b("Exception occurred while binding to Install Referrer Service", e.getMessage());
                                                            }
                                                        } catch (RuntimeException e2) {
                                                            e = e2;
                                                            i2 = 1;
                                                        }
                                                    } catch (RuntimeException e3) {
                                                        e = e3;
                                                        i2 = 1;
                                                    }
                                                } else {
                                                    i2 = 1;
                                                    f4l.m(k2lVar2);
                                                    k2lVar2.A.a("Play Store version 8.3.73 or higher required for Install Referrer");
                                                }
                                            } else {
                                                i2 = 1;
                                            }
                                        }
                                    }
                                } else {
                                    f4l.m(k2lVar2);
                                    k2lVar2.D.a("Install Referrer Reporter is not available");
                                }
                                str2 = "_dac";
                                i2 = 1;
                            }
                            g().P();
                            n0();
                            bundle2 = new Bundle();
                            j7 = j2;
                            bundle2.putLong("_c", j7);
                            bundle2.putLong("_r", j7);
                            bundle2.putLong("_uwa", 0L);
                            bundle2.putLong("_pfo", 0L);
                            bundle2.putLong("_sys", 0L);
                            bundle2.putLong("_sysu", 0L);
                            bundle2.putLong("_et", j7);
                            if (z2) {
                                bundle2.putLong(str2, j7);
                            }
                            ual.p(str3);
                            wzk wzkVar7 = this.u;
                            W(wzkVar7);
                            jR0 = wzkVar7.r0(str3);
                            f4lVar2 = f4lVar3;
                            if (f4lVar2.q.getPackageManager() == null) {
                                d().x.b("PackageManager is null, first open report might be inaccurate. appId", k2l.d0(str3));
                                velVar2 = velVar;
                            } else {
                                try {
                                    packageInfoA = ufk.a(f4lVar2.q).a(0, str3);
                                } catch (PackageManager.NameNotFoundException e4) {
                                    d().x.c(k2l.d0(str3), e4, "Package info is null, first open report might be inaccurate. appId");
                                    packageInfoA = null;
                                }
                                if (packageInfoA != null) {
                                    j9 = packageInfoA.firstInstallTime;
                                    if (j9 != 0) {
                                        if (j9 != packageInfoA.lastUpdateTime) {
                                            i3 = i2;
                                        } else if (jR0 == 0) {
                                            bundle2.putLong("_uwa", 1L);
                                            i3 = 0;
                                            jR0 = 0;
                                        } else {
                                            i3 = 0;
                                        }
                                        if (i2 != i3) {
                                            j10 = 0;
                                        } else {
                                            j10 = 1;
                                        }
                                        velVar2 = velVar;
                                        Y(new acl(j6, Long.valueOf(j10), "_fi", "auto"), velVar2);
                                    } else {
                                        velVar2 = velVar;
                                    }
                                } else {
                                    velVar2 = velVar;
                                }
                                try {
                                    applicationInfo = ((Context) ufk.a(f4lVar2.q).a).getPackageManager().getApplicationInfo(str3, 0);
                                } catch (PackageManager.NameNotFoundException e5) {
                                    d().x.c(k2l.d0(str3), e5, "Application info is null, first open report might be inaccurate. appId");
                                    applicationInfo = null;
                                }
                                if (applicationInfo != null) {
                                    if ((applicationInfo.flags & i2) != 0) {
                                        j8 = 1;
                                        bundle2.putLong("_sys", 1L);
                                    } else {
                                        j8 = 1;
                                    }
                                    if ((applicationInfo.flags & 128) != 0) {
                                        bundle2.putLong("_sysu", j8);
                                    }
                                }
                            }
                            j11 = jR0;
                            if (j11 >= 0) {
                                bundle2.putLong("_pfo", j11);
                            }
                            e().getClass();
                            bundle2.putLong(str, System.currentTimeMillis());
                            i(new itk("_f", new wsk(bundle2), "auto", j6, jElapsedRealtime), velVar2);
                        }
                    } else {
                        j4 = j3;
                        if (velVar.A) {
                            i(new itk("_cd", new wsk(new Bundle()), "auto", j4, 0L), velVar);
                        }
                    }
                    wzk wzkVar8 = this.u;
                    W(wzkVar8);
                    wzkVar8.Q0();
                    wzk wzkVar9 = this.u;
                    W(wzkVar9);
                    wzkVar9.R0();
                }
                j2 = 1;
                if (boolF0 != null) {
                    acl aclVar = new acl(j, Long.valueOf(true != boolF0.booleanValue() ? 0L : j2), "_npa", "auto");
                    j3 = j;
                    if (cclVarY0 == null || !cclVarY0.e.equals(aclVar.v)) {
                        Y(aclVar, velVar);
                    }
                } else {
                    j3 = j;
                    if (cclVarY0 != null) {
                        Z("_npa", velVar);
                    }
                }
                if (g0().j0(null, z0l.N0)) {
                    d0(velVar, velVar.V);
                    j3 = j3;
                } else {
                    d0(velVar, j3);
                }
                e0(velVar);
                if (i == 0) {
                    wzk wzkVar10 = this.u;
                    W(wzkVar10);
                    tskVarY0 = wzkVar10.y0("events", str3, "_f");
                    z = false;
                } else {
                    wzk wzkVar11 = this.u;
                    W(wzkVar11);
                    tskVarY0 = wzkVar11.y0("events", str3, "_v");
                    z = true;
                }
                if (tskVarY0 == null) {
                    j5 = ((j3 / 3600000) + j2) * 3600000;
                    if (z) {
                        Long lValueOf3 = Long.valueOf(j5);
                        j6 = j3;
                        Y(new acl(j6, lValueOf3, "_fot", "auto"), velVar);
                        g().P();
                        l3l l3lVar2 = this.D;
                        ual.p(l3lVar2);
                        f4lVar = l3lVar2.q;
                        if (str3 != null) {
                            f4lVar3 = f4lVar3;
                            str = "_elt";
                            str2 = "_dac";
                            i2 = 1;
                            k2l k2lVar4 = f4lVar.x;
                            f4l.m(k2lVar4);
                            k2lVar4.B.a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            f4lVar3 = f4lVar3;
                            str = "_elt";
                            str2 = "_dac";
                            i2 = 1;
                            k2l k2lVar5 = f4lVar.x;
                            f4l.m(k2lVar5);
                            k2lVar5.B.a("Install Referrer Reporter was called with invalid app package name");
                        }
                        g().P();
                        n0();
                        bundle2 = new Bundle();
                        j7 = j2;
                        bundle2.putLong("_c", j7);
                        bundle2.putLong("_r", j7);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        bundle2.putLong("_et", j7);
                        if (z2) {
                            bundle2.putLong(str2, j7);
                        }
                        ual.p(str3);
                        wzk wzkVar12 = this.u;
                        W(wzkVar12);
                        jR0 = wzkVar12.r0(str3);
                        f4lVar2 = f4lVar3;
                        if (f4lVar2.q.getPackageManager() == null) {
                            d().x.b("PackageManager is null, first open report might be inaccurate. appId", k2l.d0(str3));
                            velVar2 = velVar;
                        } else {
                            packageInfoA = ufk.a(f4lVar2.q).a(0, str3);
                            if (packageInfoA != null) {
                                j9 = packageInfoA.firstInstallTime;
                                if (j9 != 0) {
                                    if (j9 != packageInfoA.lastUpdateTime) {
                                        i3 = i2;
                                    } else if (jR0 == 0) {
                                        bundle2.putLong("_uwa", 1L);
                                        i3 = 0;
                                        jR0 = 0;
                                    } else {
                                        i3 = 0;
                                    }
                                    if (i2 != i3) {
                                        j10 = 0;
                                    } else {
                                        j10 = 1;
                                    }
                                    velVar2 = velVar;
                                    Y(new acl(j6, Long.valueOf(j10), "_fi", "auto"), velVar2);
                                } else {
                                    velVar2 = velVar;
                                }
                            } else {
                                velVar2 = velVar;
                            }
                            applicationInfo = ((Context) ufk.a(f4lVar2.q).a).getPackageManager().getApplicationInfo(str3, 0);
                            if (applicationInfo != null) {
                                if ((applicationInfo.flags & i2) != 0) {
                                    j8 = 1;
                                    bundle2.putLong("_sys", 1L);
                                } else {
                                    j8 = 1;
                                }
                                if ((applicationInfo.flags & 128) != 0) {
                                    bundle2.putLong("_sysu", j8);
                                }
                            }
                        }
                        j11 = jR0;
                        if (j11 >= 0) {
                            bundle2.putLong("_pfo", j11);
                        }
                        e().getClass();
                        bundle2.putLong(str, System.currentTimeMillis());
                        i(new itk("_f", new wsk(bundle2), "auto", j6, jElapsedRealtime), velVar2);
                    } else {
                        Long lValueOf4 = Long.valueOf(j5);
                        long j15 = j3;
                        Y(new acl(j15, lValueOf4, "_fvt", "auto"), velVar);
                        g().P();
                        n0();
                        bundle = new Bundle();
                        bundle.putLong("_c", 1L);
                        bundle.putLong("_r", 1L);
                        bundle.putLong("_et", 1L);
                        if (z2) {
                            bundle.putLong("_dac", 1L);
                        }
                        e().getClass();
                        bundle.putLong("_elt", System.currentTimeMillis());
                        i(new itk("_v", new wsk(bundle), "auto", j15, jElapsedRealtime), velVar);
                    }
                } else {
                    j4 = j3;
                    if (velVar.A) {
                        i(new itk("_cd", new wsk(new Bundle()), "auto", j4, 0L), velVar);
                    }
                }
                wzk wzkVar13 = this.u;
                W(wzkVar13);
                wzkVar13.Q0();
                wzk wzkVar14 = this.u;
                W(wzkVar14);
                wzkVar14.R0();
            } catch (Throwable th) {
                wzk wzkVar15 = this.u;
                W(wzkVar15);
                wzkVar15.R0();
                throw th;
            }
        }
    }

    public final long b() {
        e().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        oal oalVar = this.A;
        oalVar.b0();
        oalVar.P();
        e3l e3lVar = oalVar.B;
        long jA = e3lVar.a();
        if (jA == 0) {
            gcl gclVar = ((f4l) oalVar.q).A;
            f4l.k(gclVar);
            jA = ((long) gclVar.d1().nextInt(86400000)) + 1;
            e3lVar.b(jA);
        }
        return ((((jCurrentTimeMillis + jA) / 1000) / 60) / 60) / 24;
    }

    public final void b0(dpk dpkVar, vel velVar) throws Throwable {
        itk itkVar;
        ual.m(dpkVar.q);
        ual.p(dpkVar.t);
        ual.p(dpkVar.u);
        ual.m(dpkVar.u.t);
        g().P();
        n0();
        if (V(velVar)) {
            if (!velVar.z) {
                e0(velVar);
                return;
            }
            dpk dpkVar2 = new dpk(dpkVar);
            boolean z = false;
            dpkVar2.w = false;
            wzk wzkVar = this.u;
            W(wzkVar);
            wzkVar.P0();
            try {
                wzk wzkVar2 = this.u;
                W(wzkVar2);
                String str = dpkVar2.q;
                ual.p(str);
                dpk dpkVarC1 = wzkVar2.c1(str, dpkVar2.u.t);
                f4l f4lVar = this.E;
                if (dpkVarC1 != null && !dpkVarC1.t.equals(dpkVar2.t)) {
                    d().A.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", f4lVar.B.c(dpkVar2.u.t), dpkVar2.t, dpkVarC1.t);
                }
                if (dpkVarC1 != null && dpkVarC1.w) {
                    dpkVar2.t = dpkVarC1.t;
                    dpkVar2.v = dpkVarC1.v;
                    dpkVar2.z = dpkVarC1.z;
                    dpkVar2.x = dpkVarC1.x;
                    dpkVar2.A = dpkVarC1.A;
                    dpkVar2.w = true;
                    acl aclVar = dpkVar2.u;
                    dpkVar2.u = new acl(dpkVarC1.u.u, aclVar.d(), aclVar.t, dpkVarC1.u.x);
                } else if (TextUtils.isEmpty(dpkVar2.x)) {
                    acl aclVar2 = dpkVar2.u;
                    dpkVar2.u = new acl(dpkVar2.v, aclVar2.d(), aclVar2.t, dpkVar2.u.x);
                    dpkVar2.w = true;
                    z = true;
                }
                if (dpkVar2.w) {
                    acl aclVar3 = dpkVar2.u;
                    String str2 = dpkVar2.q;
                    ual.p(str2);
                    String str3 = dpkVar2.t;
                    String str4 = aclVar3.t;
                    long j = aclVar3.u;
                    Object objD = aclVar3.d();
                    ual.p(objD);
                    ccl cclVar = new ccl(str2, str3, str4, j, objD);
                    Object obj = cclVar.e;
                    String str5 = cclVar.c;
                    wzk wzkVar3 = this.u;
                    W(wzkVar3);
                    if (wzkVar3.X0(cclVar)) {
                        d().E.d("User property updated immediately", dpkVar2.q, f4lVar.B.c(str5), obj);
                    } else {
                        d().x.d("(2)Too many active user properties, ignoring", k2l.d0(dpkVar2.q), f4lVar.B.c(str5), obj);
                    }
                    if (z && (itkVar = dpkVar2.A) != null) {
                        l(new itk(itkVar, dpkVar2.v, 0L), velVar);
                    }
                }
                wzk wzkVar4 = this.u;
                W(wzkVar4);
                if (wzkVar4.b1(dpkVar2)) {
                    d().E.d("Conditional property added", dpkVar2.q, f4lVar.B.c(dpkVar2.u.t), dpkVar2.u.d());
                } else {
                    d().x.d("Too many conditional properties, ignoring", k2l.d0(dpkVar2.q), f4lVar.B.c(dpkVar2.u.t), dpkVar2.u.d());
                }
                wzk wzkVar5 = this.u;
                W(wzkVar5);
                wzkVar5.Q0();
            } finally {
                wzk wzkVar6 = this.u;
                W(wzkVar6);
                wzkVar6.R0();
            }
        }
    }

    @Override // defpackage.a6l
    public final dvg c() {
        return this.E.u;
    }

    public final void c0(dpk dpkVar, vel velVar) throws Throwable {
        ual.m(dpkVar.q);
        ual.p(dpkVar.u);
        ual.m(dpkVar.u.t);
        g().P();
        n0();
        if (V(velVar)) {
            if (!velVar.z) {
                e0(velVar);
                return;
            }
            wzk wzkVar = this.u;
            W(wzkVar);
            wzkVar.P0();
            try {
                e0(velVar);
                String str = dpkVar.q;
                ual.p(str);
                wzk wzkVar2 = this.u;
                W(wzkVar2);
                dpk dpkVarC1 = wzkVar2.c1(str, dpkVar.u.t);
                f4l f4lVar = this.E;
                if (dpkVarC1 != null) {
                    d().E.c(dpkVar.q, f4lVar.B.c(dpkVar.u.t), "Removing conditional user property");
                    wzk wzkVar3 = this.u;
                    W(wzkVar3);
                    wzkVar3.d1(str, dpkVar.u.t);
                    if (dpkVarC1.w) {
                        wzk wzkVar4 = this.u;
                        W(wzkVar4);
                        wzkVar4.W0(str, dpkVar.u.t);
                    }
                    itk itkVar = dpkVar.C;
                    if (itkVar != null) {
                        wsk wskVar = itkVar.t;
                        itk itkVarJ0 = m0().J0(str, itkVar.q, wskVar != null ? wskVar.i() : null, dpkVarC1.t, itkVar.v, itkVar.w, true, g0().j0(null, z0l.S0) ? this.C : h0l.s);
                        ual.p(itkVarJ0);
                        l(itkVarJ0, velVar);
                    }
                } else {
                    d().A.c(k2l.d0(dpkVar.q), f4lVar.B.c(dpkVar.u.t), "Conditional user property doesn't exist");
                }
                wzk wzkVar5 = this.u;
                W(wzkVar5);
                wzkVar5.Q0();
            } finally {
                wzk wzkVar6 = this.u;
                W(wzkVar6);
                wzkVar6.R0();
            }
        }
    }

    @Override // defpackage.a6l
    public final k2l d() {
        f4l f4lVar = this.E;
        ual.p(f4lVar);
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        return k2lVar;
    }

    public final void d0(vel velVar, long j) throws Throwable {
        wzk wzkVar = this.u;
        W(wzkVar);
        String str = velVar.q;
        ual.p(str);
        f0l f0lVarG1 = wzkVar.g1(str);
        if (f0lVarG1 != null) {
            m0();
            String str2 = velVar.t;
            String strK = f0lVarG1.K();
            String[] strArr = gcl.y;
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean zIsEmpty2 = TextUtils.isEmpty(strK);
            if (!zIsEmpty && !zIsEmpty2) {
                ual.p(str2);
                if (!str2.equals(strK)) {
                    d().A.b("New GMP App Id passed in. Removing cached database data. appId", k2l.d0(f0lVarG1.H()));
                    wzk wzkVar2 = this.u;
                    W(wzkVar2);
                    f4l f4lVar = (f4l) wzkVar2.q;
                    String strH = f0lVarG1.H();
                    wzkVar2.b0();
                    wzkVar2.P();
                    ual.m(strH);
                    try {
                        SQLiteDatabase sQLiteDatabaseS0 = wzkVar2.S0();
                        String[] strArr2 = {strH};
                        int iDelete = sQLiteDatabaseS0.delete("events", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("user_attributes", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("conditional_properties", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("apps", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("raw_events", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("raw_events_metadata", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("event_filters", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("property_filters", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("audience_filter_values", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("consent_settings", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("default_event_params", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("trigger_uris", "app_id=?", strArr2) + sQLiteDatabaseS0.delete("diagnostic_signals", "app_id=?", strArr2);
                        if (iDelete > 0) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.F.c(strH, Integer.valueOf(iDelete), "Deleted application data. app, records");
                        }
                    } catch (SQLiteException e) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.c(k2l.d0(strH), e, "Error deleting application data. appId, error");
                    }
                    f0lVarG1 = null;
                }
            }
        }
        if (f0lVarG1 != null) {
            boolean z = (f0lVarG1.T() == -2147483648L || f0lVarG1.T() == velVar.B) ? false : true;
            String strR = f0lVarG1.R();
            if (z || ((f0lVarG1.T() != -2147483648L || strR == null || strR.equals(velVar.u)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strR);
                i(new itk("_au", new wsk(bundle), "auto", j, 0L), velVar);
            }
        }
    }

    @Override // defpackage.a6l
    public final xe8 e() {
        f4l f4lVar = this.E;
        ual.p(f4lVar);
        return f4lVar.C;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0112  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x015c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x0184  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01da  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0201  */
    /* JADX WARN: Code duplicated, block: B:74:0x0217  */
    /* JADX WARN: Code duplicated, block: B:75:0x0219  */
    /* JADX WARN: Code duplicated, block: B:78:0x0230  */
    /* JADX WARN: Code duplicated, block: B:80:0x0240  */
    /* JADX WARN: Code duplicated, block: B:81:0x0242  */
    /* JADX WARN: Code duplicated, block: B:85:0x025d  */
    /* JADX WARN: Code duplicated, block: B:86:0x025f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0275  */
    /* JADX WARN: Code duplicated, block: B:92:0x0289  */
    /* JADX WARN: Code duplicated, block: B:95:0x029e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x02a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x02a1  */
    public final f0l e0(vel velVar) throws Throwable {
        boolean z;
        f4l f4lVar;
        String str;
        long j;
        String str2;
        String str3;
        String str4;
        boolean z2;
        uqk uqkVar;
        boolean z3;
        boolean z4;
        String str5;
        boolean z5;
        String str6;
        boolean z6;
        int i;
        boolean z7;
        g().P();
        n0();
        ual.p(velVar);
        boolean z8 = velVar.F;
        String str7 = velVar.q;
        ual.m(str7);
        String str8 = velVar.L;
        if (!str8.isEmpty()) {
            this.W.put(str7, new lbl(this, str8));
        }
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(str7);
        lzk lzkVarJ = a(str7).j(lzk.c(100, velVar.K));
        String strG0 = this.A.g0(velVar, lzkVarJ);
        boolean z9 = true;
        kzk kzkVar = kzk.t;
        kzk kzkVar2 = kzk.u;
        if (f0lVarG1 != null) {
            f4l f4lVar2 = f0lVarG1.a;
            if (lzkVarJ.i(kzkVar) && strG0 != null) {
                n0l n0lVar = f4lVar2.y;
                f4l.m(n0lVar);
                n0lVar.P();
                if (!strG0.equals(f0lVarG1.e)) {
                    n0l n0lVar2 = f4lVar2.y;
                    f4l.m(n0lVar2);
                    n0lVar2.P();
                    boolean zIsEmpty = TextUtils.isEmpty(f0lVarG1.e);
                    f0lVarG1.M(strG0);
                    if (z8 && !"00000000-0000-0000-0000-000000000000".equals(this.A.e0(velVar, lzkVarJ).first) && !zIsEmpty) {
                        if (lzkVarJ.i(kzkVar2)) {
                            f0lVarG1.J(p(lzkVarJ));
                            z = false;
                        } else {
                            z = true;
                        }
                        wzk wzkVar2 = this.u;
                        W(wzkVar2);
                        if (wzkVar2.Y0(str7, "_id") != null) {
                            wzk wzkVar3 = this.u;
                            W(wzkVar3);
                            if (wzkVar3.Y0(str7, "_lair") == null) {
                                e().getClass();
                                ccl cclVar = new ccl(str7, "auto", "_lair", System.currentTimeMillis(), 1L);
                                wzk wzkVar4 = this.u;
                                W(wzkVar4);
                                wzkVar4.X0(cclVar);
                            }
                        }
                    } else if (TextUtils.isEmpty(f0lVarG1.I()) && lzkVarJ.i(kzkVar2)) {
                        f0lVarG1.J(p(lzkVarJ));
                    }
                } else if (TextUtils.isEmpty(f0lVarG1.I())) {
                    f0lVarG1.J(p(lzkVarJ));
                }
            } else if (TextUtils.isEmpty(f0lVarG1.I()) && lzkVarJ.i(kzkVar2)) {
                f0lVarG1.J(p(lzkVarJ));
            }
            f4lVar = f0lVarG1.a;
            f0lVarG1.L(velVar.t);
            str = velVar.C;
            if (!TextUtils.isEmpty(str)) {
                f0lVarG1.O(str);
            }
            j = velVar.w;
            if (j != 0) {
                f0lVarG1.W(j);
            }
            str2 = velVar.u;
            if (!TextUtils.isEmpty(str2)) {
                f0lVarG1.S(str2);
            }
            f0lVarG1.U(velVar.B);
            str3 = velVar.v;
            if (str3 != null) {
                f0lVarG1.V(str3);
            }
            f0lVarG1.a(velVar.x);
            f0lVarG1.d(velVar.z);
            str4 = velVar.y;
            if (!TextUtils.isEmpty(str4)) {
                f0lVarG1.z(str4);
            }
            n0l n0lVar3 = f4lVar.y;
            f4l.m(n0lVar3);
            n0lVar3.P();
            boolean z10 = f0lVarG1.U;
            if (f0lVarG1.p != z8) {
                z2 = true;
            } else {
                z2 = false;
            }
            f0lVarG1.U = z10 | z2;
            f0lVarG1.p = z8;
            Boolean bool = velVar.H;
            n0l n0lVar4 = f4lVar.y;
            f4l.m(n0lVar4);
            n0lVar4.P();
            f0lVarG1.U |= !Objects.equals(f0lVarG1.q, bool);
            f0lVarG1.q = bool;
            f0lVarG1.c(velVar.I);
            String str9 = velVar.M;
            n0l n0lVar5 = f4lVar.y;
            f4l.m(n0lVar5);
            n0lVar5.P();
            f0lVarG1.U |= !Objects.equals(f0lVarG1.t, str9);
            f0lVarG1.t = str9;
            uqkVar = uqk.t;
            if (g0().j0(null, z0l.K0)) {
                f0lVarG1.B(velVar.J);
            } else {
                if (g0().j0(null, z0l.J0)) {
                    f0lVarG1.B(null);
                }
            }
            z3 = velVar.N;
            n0l n0lVar6 = f4lVar.y;
            f4l.m(n0lVar6);
            n0lVar6.P();
            boolean z11 = f0lVarG1.U;
            if (f0lVarG1.u != z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            f0lVarG1.U = z11 | z4;
            f0lVarG1.u = z3;
            str5 = velVar.T;
            n0l n0lVar7 = f4lVar.y;
            f4l.m(n0lVar7);
            n0lVar7.P();
            boolean z12 = f0lVarG1.U;
            if (f0lVarG1.C != str5) {
                z5 = true;
            } else {
                z5 = false;
            }
            f0lVarG1.U = z12 | z5;
            f0lVarG1.C = str5;
            krk.t.get();
            if (g0().j0(null, z0l.M0)) {
                i = velVar.R;
                n0l n0lVar8 = f4lVar.y;
                f4l.m(n0lVar8);
                n0lVar8.P();
                boolean z13 = f0lVarG1.U;
                if (f0lVarG1.x != i) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                f0lVarG1.U = z13 | z7;
                f0lVarG1.x = i;
            }
            f0lVarG1.D(velVar.O);
            str6 = velVar.U;
            n0l n0lVar9 = f4lVar.y;
            f4l.m(n0lVar9);
            n0lVar9.P();
            boolean z14 = f0lVarG1.U;
            if (f0lVarG1.G != str6) {
                z6 = true;
            } else {
                z6 = false;
            }
            f0lVarG1.U = z14 | z6;
            f0lVarG1.G = str6;
            int i2 = velVar.W;
            n0l n0lVar10 = f4lVar.y;
            f4l.m(n0lVar10);
            n0lVar10.P();
            f0lVarG1.U |= f0lVarG1.I != i2;
            f0lVarG1.I = i2;
            if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                f0lVarG1.v(velVar.Y);
                f0lVarG1.w(velVar.Z);
                f0lVarG1.x(velVar.a0);
            }
            if (!f0lVarG1.o()) {
                z9 = z;
            } else if (!z) {
                return f0lVarG1;
            }
            wzk wzkVar5 = this.u;
            W(wzkVar5);
            wzkVar5.f0(f0lVarG1, z9);
            return f0lVarG1;
        }
        f0lVarG1 = new f0l(this.E, str7);
        if (lzkVarJ.i(kzkVar2)) {
            f0lVarG1.J(p(lzkVarJ));
        }
        if (lzkVarJ.i(kzkVar)) {
            f0lVarG1.M(strG0);
        }
        z = false;
        f4lVar = f0lVarG1.a;
        f0lVarG1.L(velVar.t);
        str = velVar.C;
        if (!TextUtils.isEmpty(str)) {
            f0lVarG1.O(str);
        }
        j = velVar.w;
        if (j != 0) {
            f0lVarG1.W(j);
        }
        str2 = velVar.u;
        if (!TextUtils.isEmpty(str2)) {
            f0lVarG1.S(str2);
        }
        f0lVarG1.U(velVar.B);
        str3 = velVar.v;
        if (str3 != null) {
            f0lVarG1.V(str3);
        }
        f0lVarG1.a(velVar.x);
        f0lVarG1.d(velVar.z);
        str4 = velVar.y;
        if (!TextUtils.isEmpty(str4)) {
            f0lVarG1.z(str4);
        }
        n0l n0lVar11 = f4lVar.y;
        f4l.m(n0lVar11);
        n0lVar11.P();
        boolean z15 = f0lVarG1.U;
        if (f0lVarG1.p != z8) {
            z2 = true;
        } else {
            z2 = false;
        }
        f0lVarG1.U = z15 | z2;
        f0lVarG1.p = z8;
        Boolean bool2 = velVar.H;
        n0l n0lVar12 = f4lVar.y;
        f4l.m(n0lVar12);
        n0lVar12.P();
        f0lVarG1.U |= !Objects.equals(f0lVarG1.q, bool2);
        f0lVarG1.q = bool2;
        f0lVarG1.c(velVar.I);
        String str10 = velVar.M;
        n0l n0lVar13 = f4lVar.y;
        f4l.m(n0lVar13);
        n0lVar13.P();
        f0lVarG1.U |= !Objects.equals(f0lVarG1.t, str10);
        f0lVarG1.t = str10;
        uqkVar = uqk.t;
        if (g0().j0(null, z0l.K0)) {
            f0lVarG1.B(velVar.J);
        } else {
            if (g0().j0(null, z0l.J0)) {
                f0lVarG1.B(null);
            }
        }
        z3 = velVar.N;
        n0l n0lVar14 = f4lVar.y;
        f4l.m(n0lVar14);
        n0lVar14.P();
        boolean z16 = f0lVarG1.U;
        if (f0lVarG1.u != z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        f0lVarG1.U = z16 | z4;
        f0lVarG1.u = z3;
        str5 = velVar.T;
        n0l n0lVar15 = f4lVar.y;
        f4l.m(n0lVar15);
        n0lVar15.P();
        boolean z17 = f0lVarG1.U;
        if (f0lVarG1.C != str5) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0lVarG1.U = z17 | z5;
        f0lVarG1.C = str5;
        krk.t.get();
        if (g0().j0(null, z0l.M0)) {
            i = velVar.R;
            n0l n0lVar16 = f4lVar.y;
            f4l.m(n0lVar16);
            n0lVar16.P();
            boolean z18 = f0lVarG1.U;
            if (f0lVarG1.x != i) {
                z7 = true;
            } else {
                z7 = false;
            }
            f0lVarG1.U = z18 | z7;
            f0lVarG1.x = i;
        }
        f0lVarG1.D(velVar.O);
        str6 = velVar.U;
        n0l n0lVar17 = f4lVar.y;
        f4l.m(n0lVar17);
        n0lVar17.P();
        boolean z19 = f0lVarG1.U;
        if (f0lVarG1.G != str6) {
            z6 = true;
        } else {
            z6 = false;
        }
        f0lVarG1.U = z19 | z6;
        f0lVarG1.G = str6;
        int i3 = velVar.W;
        n0l n0lVar18 = f4lVar.y;
        f4l.m(n0lVar18);
        n0lVar18.P();
        f0lVarG1.U |= f0lVarG1.I != i3;
        f0lVarG1.I = i3;
        if (((Boolean) z0l.f1.a(null)).booleanValue()) {
            f0lVarG1.v(velVar.Y);
            f0lVarG1.w(velVar.Z);
            f0lVarG1.x(velVar.a0);
        }
        if (!f0lVarG1.o()) {
            z9 = z;
        } else if (!z) {
            return f0lVarG1;
        }
        wzk wzkVar6 = this.u;
        W(wzkVar6);
        wzkVar6.f0(f0lVarG1, z9);
        return f0lVarG1;
    }

    public final void f(String str, itk itkVar) throws Throwable {
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(str);
        if (f0lVarG1 != null) {
            f4l f4lVar = f0lVarG1.a;
            if (!TextUtils.isEmpty(f0lVarG1.R())) {
                Boolean boolQ = Q(f0lVarG1);
                if (boolQ == null) {
                    if (!"_ui".equals(itkVar.q)) {
                        d().A.b("Could not find package. appId", k2l.d0(str));
                    }
                } else if (!boolQ.booleanValue()) {
                    d().x.b("App version does not match; dropping event. appId", k2l.d0(str));
                    return;
                }
                String strK = f0lVarG1.K();
                String strR = f0lVarG1.R();
                long jT = f0lVarG1.T();
                n0l n0lVar = f4lVar.y;
                f4l.m(n0lVar);
                n0lVar.P();
                String str2 = f0lVarG1.l;
                n0l n0lVar2 = f4lVar.y;
                f4l.m(n0lVar2);
                n0lVar2.P();
                long j = f0lVarG1.m;
                n0l n0lVar3 = f4lVar.y;
                f4l.m(n0lVar3);
                n0lVar3.P();
                long j2 = f0lVarG1.n;
                n0l n0lVar4 = f4lVar.y;
                f4l.m(n0lVar4);
                n0lVar4.P();
                boolean z = f0lVarG1.o;
                String strN = f0lVarG1.N();
                n0l n0lVar5 = f4lVar.y;
                f4l.m(n0lVar5);
                n0lVar5.P();
                boolean z2 = f0lVarG1.p;
                Boolean boolA = f0lVarG1.A();
                long jB = f0lVarG1.b();
                n0l n0lVar6 = f4lVar.y;
                f4l.m(n0lVar6);
                n0lVar6.P();
                ArrayList arrayList = f0lVarG1.s;
                String strG = a(str).g();
                boolean zC = f0lVarG1.C();
                n0l n0lVar7 = f4lVar.y;
                f4l.m(n0lVar7);
                n0lVar7.P();
                long j3 = f0lVarG1.v;
                int i = a(str).b;
                String str3 = q0(str).b;
                n0l n0lVar8 = f4lVar.y;
                f4l.m(n0lVar8);
                n0lVar8.P();
                int i2 = f0lVarG1.x;
                n0l n0lVar9 = f4lVar.y;
                f4l.m(n0lVar9);
                n0lVar9.P();
                long j4 = f0lVarG1.B;
                String strG2 = f0lVarG1.G();
                String strS = f0lVarG1.s();
                int iT = f0lVarG1.t();
                n0l n0lVar10 = f4lVar.y;
                f4l.m(n0lVar10);
                n0lVar10.P();
                long j5 = f0lVarG1.K;
                n0l n0lVar11 = f4lVar.y;
                f4l.m(n0lVar11);
                n0lVar11.P();
                boolean z3 = f0lVarG1.L;
                n0l n0lVar12 = f4lVar.y;
                f4l.m(n0lVar12);
                n0lVar12.P();
                i(itkVar, new vel(str, strK, strR, jT, str2, j, j2, (String) null, z, false, strN, 0L, 0, z2, false, boolA, jB, (List) arrayList, strG, "", (String) null, zC, j3, i, str3, i2, j4, strG2, strS, 0L, iT, 0L, j5, z3, f0lVarG1.M));
                return;
            }
        }
        d().E.b("No app data available; dropping event", str);
    }

    @Override // defpackage.a6l
    public final n0l g() {
        f4l f4lVar = this.E;
        ual.p(f4lVar);
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        return n0lVar;
    }

    public final zrk g0() {
        f4l f4lVar = this.E;
        ual.p(f4lVar);
        return f4lVar.v;
    }

    @Override // defpackage.a6l
    public final Context h() {
        return this.E.q;
    }

    public final c4l h0() {
        c4l c4lVar = this.q;
        W(c4lVar);
        return c4lVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00df  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0101: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:258), block:B:36:0x0100 */
    public final void i(itk itkVar, vel velVar) throws Throwable {
        Throwable th;
        Cursor cursorRawQuery;
        Cursor cursor;
        Bundle bundleM0;
        itk itkVarB;
        wsk wskVar;
        String string;
        String str = velVar.q;
        ual.m(str);
        m2l m2lVarA = m2l.a(itkVar);
        Bundle bundle = m2lVarA.e;
        gcl gclVarM0 = m0();
        wzk wzkVar = this.u;
        W(wzkVar);
        f4l f4lVar = (f4l) wzkVar.q;
        wzkVar.P();
        wzkVar.b0();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = wzkVar.S0().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            n6l n6lVar = (n6l) ((k6l) ybl.L0(n6l.J(), cursorRawQuery.getBlob(0))).e();
                            wzkVar.a0();
                            bundleM0 = ybl.m0(n6lVar.v());
                            cursorRawQuery.close();
                        } catch (IOException e) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.c(k2l.d0(str), e, "Failed to retrieve default event parameters. appId");
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            bundleM0 = null;
                        }
                        gclVarM0.p0(bundle, bundleM0);
                        gcl gclVarM1 = m0();
                        zrk zrkVarG0 = g0();
                        zrkVarG0.getClass();
                        gclVarM1.n0(m2lVarA, Math.max(Math.min(zrkVarG0.h0(str, z0l.h0), 100), 25));
                        itkVarB = m2lVarA.b();
                        if (!g0().j0(null, z0l.O0) && "_cmp".equals(itkVarB.q)) {
                            wskVar = itkVarB.t;
                            if ("referrer API v2".equals(wskVar.q.getString("_cis"))) {
                                string = wskVar.q.getString("gclid");
                                if (!TextUtils.isEmpty(string)) {
                                    Y(new acl(itkVarB.v, string, "_lgclid", "auto"), velVar);
                                }
                            }
                        }
                        j(itkVarB, velVar);
                    }
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.F.a("Default event parameters not found");
                } catch (SQLiteException e2) {
                    e = e2;
                    k2l k2lVar3 = f4lVar.x;
                    f4l.m(k2lVar3);
                    k2lVar3.x.b("Error selecting default event parameters", e);
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        bundleM0 = null;
        gclVarM0.p0(bundle, bundleM0);
        gcl gclVarM2 = m0();
        zrk zrkVarG1 = g0();
        zrkVarG1.getClass();
        gclVarM2.n0(m2lVarA, Math.max(Math.min(zrkVarG1.h0(str, z0l.h0), 100), 25));
        itkVarB = m2lVarA.b();
        if (!g0().j0(null, z0l.O0)) {
            wskVar = itkVarB.t;
            if ("referrer API v2".equals(wskVar.q.getString("_cis"))) {
                string = wskVar.q.getString("gclid");
                if (!TextUtils.isEmpty(string)) {
                    Y(new acl(itkVarB.v, string, "_lgclid", "auto"), velVar);
                }
            }
        }
        j(itkVarB, velVar);
    }

    public final wzk i0() {
        wzk wzkVar = this.u;
        W(wzkVar);
        return wzkVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0129 A[Catch: all -> 0x037f, TryCatch #0 {all -> 0x037f, blocks: (B:27:0x00cf, B:29:0x00d9, B:31:0x00e4, B:33:0x00f0, B:35:0x00fd, B:37:0x010a, B:38:0x0129, B:39:0x0136, B:41:0x0148, B:43:0x0171, B:44:0x0175, B:47:0x017d, B:49:0x0185, B:51:0x01a8, B:53:0x01b3, B:54:0x01c3, B:56:0x01d6, B:58:0x01ff, B:59:0x020c, B:61:0x0212, B:63:0x021a, B:65:0x024b, B:66:0x024e, B:67:0x025f, B:69:0x0269, B:70:0x0280, B:72:0x0295, B:74:0x02c4, B:75:0x02d1, B:77:0x02d7, B:79:0x02df, B:81:0x0307, B:83:0x0332, B:85:0x0336, B:86:0x0339, B:82:0x031b, B:87:0x034c, B:89:0x0357, B:90:0x036e, B:73:0x02b6, B:57:0x01f1, B:42:0x0163), top: B:96:0x00cf }] */
    public final void j(itk itkVar, vel velVar) throws Throwable {
        List listF1;
        f4l f4lVar;
        List listF2;
        List<dpk> listF3;
        long j;
        String str;
        ual.p(velVar);
        String str2 = velVar.q;
        ual.m(str2);
        g().P();
        n0();
        long j2 = itkVar.v;
        long j3 = itkVar.w;
        m2l m2lVarA = m2l.a(itkVar);
        g().P();
        v0l v0lVar = this.Y;
        if (v0lVar == null || (str = this.Z) == null || !str.equals(str2)) {
            v0lVar = null;
        }
        gcl.b1(v0lVar, m2lVarA.e, false);
        itk itkVarB = m2lVarA.b();
        l0();
        if (TextUtils.isEmpty(velVar.t)) {
            return;
        }
        if (!velVar.z) {
            e0(velVar);
            return;
        }
        List list = velVar.J;
        if (list != null) {
            String str3 = itkVarB.q;
            if (!list.contains(str3)) {
                d().E.d("Dropping non-safelisted event. appId, event name, origin", str2, str3, itkVarB.u);
                if (g0().j0(str2, z0l.Q0) && g0().j0(str2, z0l.U0)) {
                    wzk wzkVar = this.u;
                    W(wzkVar);
                    wzkVar.K0(1L, 0L, str2, "event_dropped_count", "not_safelisted");
                    return;
                }
                return;
            }
            Bundle bundleI = itkVarB.t.i();
            bundleI.putLong("ga_safelisted", 1L);
            itkVarB = new itk(str3, new wsk(bundleI), itkVarB.u, itkVarB.v, itkVarB.w);
            str2 = str2;
        }
        wzk wzkVar2 = this.u;
        W(wzkVar2);
        wzkVar2.P0();
        try {
            String str4 = itkVarB.q;
            if ("_s".equals(str4)) {
                wzk wzkVar3 = this.u;
                W(wzkVar3);
                if (!wzkVar3.E0(str2, "_s") && itkVarB.t.q.getLong("_sid") != 0) {
                    wzk wzkVar4 = this.u;
                    W(wzkVar4);
                    if (wzkVar4.E0(str2, "_f")) {
                        wzk wzkVar5 = this.u;
                        W(wzkVar5);
                        wzkVar5.H0(str2, null, "_sid", k(str2, itkVarB));
                    } else {
                        wzk wzkVar6 = this.u;
                        W(wzkVar6);
                        if (wzkVar6.E0(str2, "_v")) {
                            wzk wzkVar7 = this.u;
                            W(wzkVar7);
                            wzkVar7.H0(str2, null, "_sid", k(str2, itkVarB));
                        } else {
                            wzk wzkVar8 = this.u;
                            W(wzkVar8);
                            e().getClass();
                            wzkVar8.H0(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", k(str2, itkVarB));
                        }
                    }
                }
            }
            wzk wzkVar9 = this.u;
            W(wzkVar9);
            ual.m(str2);
            wzkVar9.P();
            wzkVar9.b0();
            int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i < 0) {
                k2l k2lVar = ((f4l) wzkVar9.q).x;
                f4l.m(k2lVar);
                k2lVar.A.c(k2l.d0(str2), Long.valueOf(j2), "Invalid time querying timed out conditional properties");
                listF1 = Collections.EMPTY_LIST;
            } else {
                listF1 = wzkVar9.f1("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j2)});
            }
            Iterator it = listF1.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                f4lVar = this.E;
                if (!zHasNext) {
                    break;
                }
                dpk dpkVar = (dpk) it.next();
                if (dpkVar != null) {
                    Iterator it2 = it;
                    d().F.d("User property timed out", dpkVar.q, f4lVar.B.c(dpkVar.u.t), dpkVar.u.d());
                    itk itkVar2 = dpkVar.y;
                    if (itkVar2 != null) {
                        j = j3;
                        l(new itk(itkVar2, j2, j), velVar);
                    } else {
                        j = j3;
                    }
                    wzk wzkVar10 = this.u;
                    W(wzkVar10);
                    wzkVar10.d1(str2, dpkVar.u.t);
                    it = it2;
                    j3 = j;
                }
            }
            long j4 = j3;
            wzk wzkVar11 = this.u;
            W(wzkVar11);
            ual.m(str2);
            wzkVar11.P();
            wzkVar11.b0();
            if (i < 0) {
                k2l k2lVar2 = ((f4l) wzkVar11.q).x;
                f4l.m(k2lVar2);
                k2lVar2.A.c(k2l.d0(str2), Long.valueOf(j2), "Invalid time querying expired conditional properties");
                listF2 = Collections.EMPTY_LIST;
            } else {
                listF2 = wzkVar11.f1("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j2)});
            }
            ArrayList arrayList = new ArrayList(listF2.size());
            Iterator it3 = listF2.iterator();
            while (it3.hasNext()) {
                dpk dpkVar2 = (dpk) it3.next();
                if (dpkVar2 != null) {
                    Iterator it4 = it3;
                    int i2 = i;
                    d().F.d("User property expired", dpkVar2.q, f4lVar.B.c(dpkVar2.u.t), dpkVar2.u.d());
                    wzk wzkVar12 = this.u;
                    W(wzkVar12);
                    wzkVar12.W0(str2, dpkVar2.u.t);
                    itk itkVar3 = dpkVar2.C;
                    if (itkVar3 != null) {
                        arrayList.add(itkVar3);
                    }
                    wzk wzkVar13 = this.u;
                    W(wzkVar13);
                    wzkVar13.d1(str2, dpkVar2.u.t);
                    it3 = it4;
                    i = i2;
                }
            }
            int i3 = i;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                l(new itk((itk) arrayList.get(i4), j2, j4), velVar);
                i4++;
                j4 = j4;
            }
            long j5 = j4;
            wzk wzkVar14 = this.u;
            W(wzkVar14);
            ual.m(str2);
            ual.m(str4);
            wzkVar14.P();
            wzkVar14.b0();
            if (i3 < 0) {
                f4l f4lVar2 = (f4l) wzkVar14.q;
                k2l k2lVar3 = f4lVar2.x;
                f4l.m(k2lVar3);
                k2lVar3.A.d("Invalid time querying triggered conditional properties", k2l.d0(str2), f4lVar2.B.a(str4), Long.valueOf(j2));
                listF3 = Collections.EMPTY_LIST;
            } else {
                listF3 = wzkVar14.f1("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j2)});
            }
            ArrayList arrayList2 = new ArrayList(listF3.size());
            for (dpk dpkVar3 : listF3) {
                if (dpkVar3 != null) {
                    acl aclVar = dpkVar3.u;
                    String str5 = dpkVar3.q;
                    ual.p(str5);
                    long j6 = j2;
                    String str6 = dpkVar3.t;
                    String str7 = aclVar.t;
                    Object objD = aclVar.d();
                    ual.p(objD);
                    ccl cclVar = new ccl(str5, str6, str7, j6, objD);
                    j2 = j6;
                    Object obj = cclVar.e;
                    String str8 = cclVar.c;
                    wzk wzkVar15 = this.u;
                    W(wzkVar15);
                    if (wzkVar15.X0(cclVar)) {
                        d().F.d("User property triggered", dpkVar3.q, f4lVar.B.c(str8), obj);
                    } else {
                        d().x.d("Too many active user properties, ignoring", k2l.d0(dpkVar3.q), f4lVar.B.c(str8), obj);
                    }
                    itk itkVar4 = dpkVar3.A;
                    if (itkVar4 != null) {
                        arrayList2.add(itkVar4);
                    }
                    dpkVar3.u = new acl(cclVar);
                    dpkVar3.w = true;
                    wzk wzkVar16 = this.u;
                    W(wzkVar16);
                    wzkVar16.b1(dpkVar3);
                }
            }
            l(itkVarB, velVar);
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                long j7 = j5;
                l(new itk((itk) arrayList2.get(i5), j2, j7), velVar);
                i5++;
                j5 = j7;
            }
            wzk wzkVar17 = this.u;
            W(wzkVar17);
            wzkVar17.Q0();
        } finally {
            wzk wzkVar18 = this.u;
            W(wzkVar18);
            wzkVar18.R0();
        }
    }

    public final z2l j0() {
        z2l z2lVar = this.v;
        if (z2lVar != null) {
            return z2lVar;
        }
        ds.r("Network broadcast receiver not created");
        return null;
    }

    public final Bundle k(String str, itk itkVar) throws Throwable {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", itkVar.t.q.getLong("_sid"));
        wzk wzkVar = this.u;
        W(wzkVar);
        ccl cclVarY0 = wzkVar.Y0(str, "_sno");
        if (cclVarY0 != null) {
            Object obj = cclVarY0.e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final lmk k0() {
        lmk lmkVar = this.x;
        W(lmkVar);
        return lmkVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x039b A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:104:0x03d9 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x03eb A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0447 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x044d A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0462 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x048a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x048c A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x04a6 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x04ac A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x04d4 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x04ff A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x051f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0523 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0541  */
    /* JADX WARN: Code duplicated, block: B:144:0x0560 A[Catch: all -> 0x0bbc, TRY_ENTER, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x057c A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x058c A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x05e6 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0624 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x064a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x06d9 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0718 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0723 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x072e A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0739 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0746 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x074f  */
    /* JADX WARN: Code duplicated, block: B:197:0x075d A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0784 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x07b4 A[Catch: all -> 0x0bb9, TryCatch #4 {all -> 0x0bb9, blocks: (B:203:0x07b0, B:205:0x07b4, B:208:0x07c8, B:211:0x07dc, B:213:0x07e4, B:215:0x07f0, B:217:0x07fa, B:219:0x0808, B:221:0x0822, B:223:0x083c, B:225:0x084a, B:226:0x0853, B:229:0x0866, B:231:0x08a9, B:232:0x08ac, B:234:0x08b6), top: B:316:0x07b0 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x07c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x0860  */
    /* JADX WARN: Code duplicated, block: B:231:0x08a9 A[Catch: all -> 0x0bb9, TryCatch #4 {all -> 0x0bb9, blocks: (B:203:0x07b0, B:205:0x07b4, B:208:0x07c8, B:211:0x07dc, B:213:0x07e4, B:215:0x07f0, B:217:0x07fa, B:219:0x0808, B:221:0x0822, B:223:0x083c, B:225:0x084a, B:226:0x0853, B:229:0x0866, B:231:0x08a9, B:232:0x08ac, B:234:0x08b6), top: B:316:0x07b0 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x08b6 A[Catch: all -> 0x0bb9, TRY_LEAVE, TryCatch #4 {all -> 0x0bb9, blocks: (B:203:0x07b0, B:205:0x07b4, B:208:0x07c8, B:211:0x07dc, B:213:0x07e4, B:215:0x07f0, B:217:0x07fa, B:219:0x0808, B:221:0x0822, B:223:0x083c, B:225:0x084a, B:226:0x0853, B:229:0x0866, B:231:0x08a9, B:232:0x08ac, B:234:0x08b6), top: B:316:0x07b0 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x08d4 A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0918 A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0930  */
    /* JADX WARN: Code duplicated, block: B:246:0x093b A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0959 A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0972 A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x09bc A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x09ce A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:262:0x09dd A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x09fb A[Catch: all -> 0x0bb7, TRY_LEAVE, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:267:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:274:0x0a75 A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x0ab1 A[Catch: all -> 0x0bb7, TryCatch #3 {all -> 0x0bb7, blocks: (B:236:0x08bd, B:238:0x08d4, B:239:0x08dd, B:241:0x0918, B:242:0x0927, B:244:0x0933, B:246:0x093b, B:248:0x0945, B:249:0x094f, B:251:0x0959, B:252:0x0963, B:253:0x096c, B:255:0x0972, B:257:0x09bc, B:259:0x09ce, B:263:0x09e9, B:265:0x09fb, B:262:0x09dd, B:269:0x0a10, B:270:0x0a52, B:271:0x0a5d, B:272:0x0a6f, B:274:0x0a75, B:284:0x0ac7, B:285:0x0b1a, B:287:0x0b2b, B:299:0x0b88, B:290:0x0b41, B:292:0x0b45, B:278:0x0a85, B:280:0x0ab1, B:295:0x0b5c, B:296:0x0b73, B:298:0x0b75), top: B:315:0x08bd, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:283:0x0ac5 A[EDGE_INSN: B:283:0x0ac5->B:284:0x0ac7 BREAK  A[LOOP:2: B:272:0x0a6f->B:333:?]] */
    /* JADX WARN: Code duplicated, block: B:287:0x0b2b A[Catch: SQLiteException -> 0x0b44, all -> 0x0bb7, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x0b44, blocks: (B:285:0x0b1a, B:287:0x0b2b), top: B:312:0x0b1a, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:289:0x0b3f  */
    /* JADX WARN: Code duplicated, block: B:316:0x07b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0a0a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0a85 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0a81 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:? A[LOOP:2: B:272:0x0a6f->B:333:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x025f A[PHI: r38
      0x025f: PHI (r38v3 long) = (r38v0 long), (r38v0 long), (r38v4 long) binds: [B:79:0x02cf, B:81:0x02dd, B:60:0x025d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0277 A[Catch: all -> 0x0bbc, TRY_ENTER, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x028c A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02c7 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02d1 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x02df A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02ed A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02f3 A[Catch: all -> 0x0bbc, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0323 A[Catch: all -> 0x0bbc, TRY_LEAVE, TryCatch #6 {all -> 0x0bbc, blocks: (B:47:0x0231, B:50:0x0240, B:52:0x0248, B:56:0x0251, B:101:0x03c9, B:110:0x03ff, B:112:0x0447, B:114:0x044d, B:116:0x0462, B:118:0x046e, B:119:0x0481, B:121:0x048c, B:123:0x04a6, B:125:0x04ac, B:126:0x04c1, B:128:0x04d4, B:130:0x04e0, B:131:0x04f3, B:134:0x04ff, B:138:0x0523, B:139:0x0538, B:141:0x0543, B:144:0x0560, B:145:0x0574, B:147:0x057c, B:149:0x0586, B:151:0x058c, B:152:0x0593, B:153:0x05a0, B:159:0x05e6, B:160:0x05f9, B:162:0x0624, B:165:0x064c, B:167:0x0656, B:169:0x0698, B:171:0x06a4, B:175:0x06bb, B:178:0x06e9, B:180:0x0718, B:181:0x071b, B:183:0x0723, B:184:0x0726, B:186:0x072e, B:187:0x0731, B:189:0x0739, B:190:0x073c, B:192:0x0746, B:195:0x0752, B:197:0x075d, B:198:0x0760, B:200:0x0784, B:201:0x0787, B:210:0x07d3, B:177:0x06d9, B:156:0x05cd, B:104:0x03d9, B:105:0x03e5, B:107:0x03eb, B:109:0x03f9, B:63:0x0269, B:66:0x0277, B:68:0x028c, B:73:0x029f, B:78:0x02cb, B:80:0x02d1, B:82:0x02df, B:84:0x02ed, B:86:0x02f3, B:98:0x0391, B:100:0x039b, B:87:0x0323, B:88:0x0345, B:90:0x034b, B:97:0x0371, B:96:0x035e, B:76:0x02ab, B:77:0x02c7), top: B:320:0x0231, inners: #5 }] */
    public final void l(itk itkVar, vel velVar) throws Throwable {
        long j;
        sbl sblVar;
        String strF;
        long j2;
        Bundle bundle;
        long jRound;
        String upperCase;
        String strConcat;
        ccl cclVarY0;
        String str;
        wzk wzkVarI0;
        String str2;
        ccl cclVar;
        String str3;
        vmb vmbVar;
        Object obj;
        double dDoubleValue;
        boolean zE1;
        boolean zEquals;
        Iterator<String> it;
        long length;
        Object objD;
        String str4;
        vmb vmbVar2;
        szk szkVarG0;
        long j3;
        long jIntValue;
        Bundle bundleI;
        wzk wzkVarI1;
        long jDelete;
        rsk rskVar;
        f4l f4lVar;
        String str5;
        tsk tskVarT0;
        rsk rskVar2;
        tsk tskVar;
        i7l i7lVarZ;
        String str6;
        String str7;
        String str8;
        String str9;
        long j4;
        long j5;
        long j6;
        long j7;
        lzk lzkVarJ;
        kzk kzkVar;
        boolean z;
        Pair pairE0;
        f0l f0lVarG1;
        f0l f0lVarG2;
        int i;
        List listZ0;
        int i2;
        wzk wzkVarI2;
        long jJ0;
        wzk wzkVarI3;
        rsk rskVar3;
        Iterator<String> it2;
        String str10;
        boolean zO0;
        szk szkVarG1;
        long j8;
        String str11;
        ContentValues contentValues;
        String str12;
        String str13;
        ybl yblVarL0;
        long jJ1;
        long jF0;
        zrk zrkVarG0;
        x0l x0lVar;
        ccl cclVarY1;
        Object obj2;
        long jMax;
        long jIntValue2;
        Object obj3;
        String str14;
        f4l f4lVar2;
        ual.p(velVar);
        long j9 = velVar.a0;
        long j10 = velVar.Y;
        boolean z2 = velVar.Z;
        boolean z3 = velVar.z;
        String str15 = velVar.q;
        ual.m(str15);
        long jNanoTime = System.nanoTime();
        g().P();
        n0();
        l0();
        String str16 = velVar.t;
        if (TextUtils.isEmpty(str16)) {
            return;
        }
        if (!z3) {
            e0(velVar);
            return;
        }
        boolean zJ0 = g0().j0(str15, z0l.Q0);
        c4l c4lVarH0 = h0();
        String str17 = itkVar.q;
        boolean zN0 = c4lVarH0.n0(str15, str17);
        f4l f4lVar3 = this.E;
        vmb vmbVar3 = this.c0;
        if (zN0) {
            if (zJ0 && g0().j0(str15, z0l.T0)) {
                obj3 = null;
                str14 = "_err";
                f4lVar2 = f4lVar3;
                i0().K0(1L, 0L, str15, "event_dropped_count", "blocklisted");
                str15 = str15;
            } else {
                obj3 = null;
                str14 = "_err";
                f4lVar2 = f4lVar3;
            }
            d().A.c(k2l.d0(str15), f4lVar2.B.a(r17), "Dropping blocked event. appId");
            if (!"1".equals(h0().b(str15, "measurement.upload.blacklist_internal")) && !"1".equals(h0().b(str15, "measurement.upload.blacklist_public"))) {
                if (str14.equals(r17)) {
                    return;
                }
                m0();
                gcl.t0(vmbVar3, str15, 11, "_ev", str17, 0);
                return;
            }
            f0l f0lVarG3 = i0().g1(str15);
            if (f0lVarG3 != null) {
                f4l f4lVar4 = f0lVarG3.a;
                n0l n0lVar = f4lVar4.y;
                f4l.m(n0lVar);
                n0lVar.P();
                long j11 = f0lVarG3.W;
                n0l n0lVar2 = f4lVar4.y;
                f4l.m(n0lVar2);
                n0lVar2.P();
                long jMax2 = Math.max(j11, f0lVarG3.V);
                e().getClass();
                long jAbs = Math.abs(System.currentTimeMillis() - jMax2);
                g0();
                if (jAbs > ((Long) z0l.X.a(obj3)).longValue()) {
                    d().E.a("Fetching config for blocked app");
                    z(f0lVarG3);
                    return;
                }
                return;
            }
            return;
        }
        if (((Boolean) z0l.f1.a(null)).booleanValue() && z2) {
            j = j9;
            if (itkVar.v - j > j10) {
                d().F.a("Current session is expired, remove the session number, ID, and engagement time");
                i0().W0(str15, "_sid");
                i0().W0(str15, "_sno");
                i0().W0(str15, "_se");
            }
        } else {
            j = j9;
        }
        m2l m2lVarA = m2l.a(itkVar);
        gcl gclVarM0 = m0();
        zrk zrkVarG1 = g0();
        zrkVarG1.getClass();
        gclVarM0.n0(m2lVarA, Math.max(Math.min(zrkVarG1.h0(str15, z0l.h0), 100), 25));
        int iMax = Math.max(Math.min(g0().h0(str15, z0l.p0), 35), 10);
        Bundle bundle2 = m2lVarA.e;
        String str18 = "_sid";
        Iterator it3 = new TreeSet(bundle2.keySet()).iterator();
        while (it3.hasNext()) {
            String str19 = (String) it3.next();
            Iterator it4 = it3;
            if ("items".equals(str19)) {
                m0().o0(bv3.z(str19, bundle2), iMax);
            }
            it3 = it4;
        }
        itk itkVarB = m2lVarA.b();
        wsk wskVar = itkVarB.t;
        String str20 = itkVarB.q;
        if (Log.isLoggable(d().f0(), 2)) {
            d().F.b("Logging event", f4lVar3.B.d(itkVarB));
        }
        i0().P0();
        try {
            e0(velVar);
            boolean z4 = "ecommerce_purchase".equals(str20) || "purchase".equals(str20) || "refund".equals(str20);
            if ("_iap".equals(str20)) {
                strF = wskVar.f();
                j2 = j10;
                bundle = wskVar.q;
                if (z4) {
                    dDoubleValue = wskVar.e().doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = bundle.getLong("value") * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                        d().A.c(k2l.d0(str15), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                        i0().Q0();
                    } else {
                        jRound = Math.round(dDoubleValue);
                        if ("refund".equals(str20)) {
                            jRound = -jRound;
                        }
                    }
                } else {
                    jRound = bundle.getLong("value");
                }
                if (TextUtils.isEmpty(strF)) {
                    z3 = z3;
                    str3 = str16;
                    str = "_err";
                    vmbVar = vmbVar3;
                } else {
                    upperCase = strF.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        cclVarY0 = i0().Y0(str15, strConcat);
                        if (cclVarY0 != null) {
                            obj = cclVarY0.e;
                            if (obj instanceof Long) {
                                long jLongValue = ((Long) obj).longValue();
                                String str21 = itkVarB.u;
                                e().getClass();
                                str = "_err";
                                cclVar = new ccl(str15, str21, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue + jRound));
                                str3 = str16;
                            } else {
                                long j12 = jRound;
                                str = "_err";
                                wzkVarI0 = i0();
                                int iH0 = g0().h0(str15, z0l.d0) - 1;
                                ual.m(str15);
                                wzkVarI0.P();
                                wzkVarI0.b0();
                                try {
                                    str2 = strConcat;
                                    try {
                                        wzkVarI0.S0().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str15, str15, String.valueOf(iH0)});
                                    } catch (SQLiteException e) {
                                        e = e;
                                        ((f4l) wzkVarI0.q).d().x.c(k2l.d0(str15), e, "Error pruning currencies. appId");
                                    }
                                } catch (SQLiteException e2) {
                                    e = e2;
                                    str2 = strConcat;
                                }
                                String str22 = itkVarB.u;
                                e().getClass();
                                str3 = str16;
                                cclVar = new ccl(str15, str22, str2, System.currentTimeMillis(), Long.valueOf(j12));
                            }
                        } else {
                            long j13 = jRound;
                            str = "_err";
                            wzkVarI0 = i0();
                            int iH1 = g0().h0(str15, z0l.d0) - 1;
                            ual.m(str15);
                            wzkVarI0.P();
                            wzkVarI0.b0();
                            str2 = strConcat;
                            wzkVarI0.S0().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str15, str15, String.valueOf(iH1)});
                            String str23 = itkVarB.u;
                            e().getClass();
                            str3 = str16;
                            cclVar = new ccl(str15, str23, str2, System.currentTimeMillis(), Long.valueOf(j13));
                        }
                        if (!i0().X0(cclVar)) {
                            d().x.d("Too many unique user properties are set. Ignoring user property. appId", k2l.d0(str15), f4lVar3.B.c(cclVar.c), cclVar.e);
                            m0();
                            str15 = str15;
                            gcl.t0(vmbVar3, str15, 9, null, null, 0);
                            vmbVar = vmbVar3;
                        }
                    } else {
                        z3 = z3;
                        str3 = str16;
                        str = "_err";
                    }
                    vmbVar = vmbVar3;
                }
                zE1 = gcl.e1(str20);
                zEquals = str.equals(str20);
                m0();
                if (wskVar == null) {
                    length = 0;
                } else {
                    it = wskVar.q.keySet().iterator();
                    length = 0;
                    while (it.hasNext()) {
                        objD = wskVar.d(it.next());
                        if (objD instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objD).length;
                        }
                    }
                }
                str4 = str15;
                vmbVar2 = vmbVar;
                szkVarG0 = i0().g0(b(), str4, length + 1, true, zE1, false, zEquals, false, false);
                j3 = szkVarG0.b;
                g0();
                jIntValue = j3 - ((long) ((Integer) z0l.l.a(null)).intValue());
                if (jIntValue <= 0) {
                    if (zE1) {
                        long j14 = szkVarG0.a;
                        g0();
                        jIntValue2 = j14 - ((long) ((Integer) z0l.n.a(null)).intValue());
                        if (jIntValue2 > 0) {
                            if (jIntValue2 % 1000 == 1) {
                                d().x.c(k2l.d0(str4), Long.valueOf(szkVarG0.a), "Data loss. Too many public events logged. appId, count");
                            }
                            m0();
                            gcl.t0(vmbVar2, str4, 16, "_ev", itkVarB.q, 0);
                            if (zJ0 && g0().j0(str4, z0l.X0)) {
                                i0().K0(1L, 0L, str4, "event_dropped_count", "quota_exceeded");
                            }
                            i0().Q0();
                        }
                    }
                    if (zEquals) {
                        jMax = szkVarG0.d - ((long) Math.max(0, Math.min(1000000, g0().h0(str4, z0l.m))));
                        if (jMax > 0) {
                            if (jMax == 1) {
                                d().x.c(k2l.d0(str4), Long.valueOf(szkVarG0.d), "Too many error events logged. appId, count");
                            }
                            i0().Q0();
                        }
                    }
                    bundleI = wskVar.i();
                    m0().s0(bundleI, "_o", itkVarB.u);
                    if (m0().H0(str4, velVar.T)) {
                        m0().s0(bundleI, "_dbg", 1L);
                        m0().s0(bundleI, "_r", 1L);
                    }
                    if ("_s".equals(str20) && (cclVarY1 = i0().Y0(str4, "_sno")) != null) {
                        obj2 = cclVarY1.e;
                        if (obj2 instanceof Long) {
                            m0().s0(bundleI, "_sno", obj2);
                        }
                    }
                    wzkVarI1 = i0();
                    ual.m(str4);
                    wzkVarI1.P();
                    wzkVarI1.b0();
                    try {
                        jDelete = wzkVarI1.S0().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, ((f4l) wzkVarI1.q).v.h0(str4, z0l.q))))});
                    } catch (SQLiteException e3) {
                        ((f4l) wzkVarI1.q).d().x.c(k2l.d0(str4), e3, "Error deleting over the limit events. appId");
                        jDelete = 0;
                    }
                    if (jDelete > 0) {
                        d().A.c(k2l.d0(str4), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    f4lVar = this.E;
                    rskVar = new rsk(f4lVar, itkVarB.u, str4, itkVarB.q, itkVarB.v, itkVarB.w, 0L, bundleI);
                    wzk wzkVarI4 = i0();
                    str5 = rskVar.b;
                    tskVarT0 = wzkVarI4.T0(str4, str5);
                    if (tskVarT0 == null) {
                        jF0 = i0().F0(str4);
                        zrkVarG0 = g0();
                        zrkVarG0.getClass();
                        x0lVar = z0l.g0;
                        if (jF0 >= Math.max(Math.min(zrkVarG0.h0(str4, x0lVar), 2000), 500) || !zE1 || m0().n1(str5)) {
                            tskVar = new tsk(str4, str5, 0L, 0L, 0L, rskVar.d, 0L, null, null, null, null);
                            rskVar2 = rskVar;
                        } else {
                            h2l h2lVar = d().x;
                            i2l i2lVarD0 = k2l.d0(str4);
                            String strA = f4lVar.B.a(str5);
                            zrk zrkVarG2 = g0();
                            zrkVarG2.getClass();
                            h2lVar.d("Too many event names used, ignoring event. appId, name, supported count", i2lVarD0, strA, Integer.valueOf(Math.max(Math.min(zrkVarG2.h0(str4, x0lVar), 2000), 500)));
                            m0();
                            gcl.t0(r11, str4, 8, null, null, 0);
                            if (zJ0 && g0().j0(str4, z0l.Y0)) {
                                g().j0(new pbl(this, str4, (byte) 1));
                            }
                        }
                    } else {
                        rsk rskVarA = rskVar.a(f4lVar, tskVarT0.f);
                        tsk tskVarA = tskVarT0.a(rskVarA.d);
                        rskVar2 = rskVarA;
                        tskVar = tskVarA;
                    }
                    i0().z0("events", tskVar);
                    g().P();
                    n0();
                    String str24 = rskVar2.a;
                    ual.m(str24);
                    ual.k(str24.equals(str4));
                    i7lVarZ = k7l.Z();
                    i7lVarZ.z();
                    i7lVarZ.j();
                    if (!TextUtils.isEmpty(str4)) {
                        i7lVarZ.p(str4);
                    }
                    str6 = velVar.v;
                    if (!TextUtils.isEmpty(str6)) {
                        i7lVarZ.n(str6);
                    }
                    str7 = velVar.u;
                    if (!TextUtils.isEmpty(str7)) {
                        i7lVarZ.q(str7);
                    }
                    str8 = velVar.M;
                    if (!TextUtils.isEmpty(str8)) {
                        i7lVarZ.J(str8);
                    }
                    str9 = str8;
                    j4 = velVar.B;
                    if (j4 != -2147483648L) {
                        i7lVarZ.E((int) j4);
                    }
                    j5 = velVar.w;
                    i7lVarZ.r(j5);
                    if (!TextUtils.isEmpty(str3)) {
                        i7lVarZ.B(str3);
                    }
                    ual.p(str4);
                    lzk lzkVarA = a(str4);
                    String str25 = velVar.K;
                    i7lVarZ.I(lzkVarA.j(lzk.c(100, str25)).f());
                    j6 = velVar.x;
                    if (j6 != 0) {
                        i7lVarZ.v(j6);
                    }
                    j7 = velVar.I;
                    i7lVarZ.H(j7);
                    g0();
                    i7lVarZ.A(bqk.a());
                    lzkVarJ = a(str4).j(lzk.c(100, str25));
                    kzkVar = kzk.t;
                    if (!lzkVarJ.i(kzkVar)) {
                        str7 = str7;
                        str3 = str3;
                        f4lVar.p().b0();
                        String str26 = Build.MODEL;
                        i7lVarZ.k();
                        f4lVar.p().b0();
                        String str27 = Build.VERSION.RELEASE;
                        i7lVarZ.c();
                        ((k7l) i7lVarZ.t).r1(str27);
                        i7lVarZ.m((int) f4lVar.p().d0());
                        i7lVarZ.l(f4lVar.p().e0());
                        i7lVarZ.K(velVar.O);
                        if (f4lVar.b()) {
                            i7lVarZ.o();
                        }
                        f0lVarG2 = i0().g1(str4);
                        if (f0lVarG2 == null) {
                            f0lVarG2 = new f0l(f4lVar, str4);
                            sblVar = this;
                            f0lVarG2.J(sblVar.p(lzkVarJ));
                            f0lVarG2.O(velVar.C);
                            f0lVarG2.L(str3);
                            if (lzkVarJ.i(kzkVar)) {
                                f0lVarG2.M(sblVar.A.g0(velVar, lzkVarJ));
                            }
                            f0lVarG2.e(0L);
                            f0lVarG2.P(0L);
                            f0lVarG2.Q(0L);
                            f0lVarG2.S(str7);
                            f0lVarG2.U(j4);
                            f0lVarG2.V(str6);
                            f0lVarG2.W(j5);
                            f0lVarG2.a(j6);
                            f0lVarG2.d(z3);
                            f0lVarG2.c(j7);
                            if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                                f0lVarG2.v(j2);
                                f0lVarG2.w(z2);
                                f0lVarG2.x(j);
                            }
                            i = 0;
                            sblVar.i0().f0(f0lVarG2, false);
                        } else {
                            i = 0;
                            sblVar = this;
                        }
                        if (lzkVarJ.i(kzk.u)) {
                            String strI = f0lVarG2.I();
                            ual.p(strI);
                            i7lVarZ.u(strI);
                        }
                        if (!TextUtils.isEmpty(f0lVarG2.N())) {
                            String strN = f0lVarG2.N();
                            ual.p(strN);
                            i7lVarZ.D(strN);
                        }
                        listZ0 = sblVar.i0().Z0(str4);
                        i2 = i;
                        while (i2 < listZ0.size()) {
                            c8l c8lVarC = e8l.C();
                            String str28 = ((ccl) listZ0.get(i2)).c;
                            c8lVarC.c();
                            ((e8l) c8lVarC.t).E(str28);
                            long j15 = ((ccl) listZ0.get(i2)).d;
                            c8lVarC.c();
                            ((e8l) c8lVarC.t).D(j15);
                            sblVar.l0().x0(c8lVarC, ((ccl) listZ0.get(i2)).e);
                            i7lVarZ.S(c8lVarC);
                            str12 = str18;
                            if (str12.equals(((ccl) listZ0.get(i2)).c)) {
                                n0l n0lVar3 = f0lVarG2.a.y;
                                f4l.m(n0lVar3);
                                n0lVar3.P();
                                if (f0lVarG2.w != 0) {
                                    yblVarL0 = sblVar.l0();
                                    if (TextUtils.isEmpty(str9)) {
                                        str13 = str9;
                                        jJ1 = 0;
                                    } else {
                                        str13 = str9;
                                        jJ1 = yblVarL0.J0(str13.getBytes(StandardCharsets.UTF_8));
                                    }
                                    n0l n0lVar4 = f0lVarG2.a.y;
                                    f4l.m(n0lVar4);
                                    n0lVar4.P();
                                    str18 = str12;
                                    if (jJ1 != f0lVarG2.w) {
                                        i7lVarZ.c();
                                        ((k7l) i7lVarZ.t).e1();
                                    }
                                } else {
                                    str18 = str12;
                                    str13 = str9;
                                }
                            } else {
                                str18 = str12;
                                str13 = str9;
                            }
                            i2++;
                            str9 = str13;
                        }
                        wzkVarI2 = sblVar.i0();
                        k7l k7lVar = (k7l) i7lVarZ.e();
                        wzkVarI2.P();
                        wzkVarI2.b0();
                        ual.m(k7lVar.t());
                        byte[] bArrA = k7lVar.a();
                        jJ0 = wzkVarI2.t.l0().J0(bArrA);
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("app_id", k7lVar.t());
                        contentValues2.put("metadata_fingerprint", Long.valueOf(jJ0));
                        contentValues2.put("metadata", bArrA);
                        wzkVarI2.S0().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                        wzkVarI3 = sblVar.i0();
                        rskVar3 = rskVar2;
                        it2 = rskVar3.g.q.keySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                c4l c4lVarH1 = sblVar.h0();
                                str10 = rskVar3.a;
                                zO0 = c4lVarH1.o0(str10, rskVar3.b);
                                szkVarG1 = sblVar.i0().g0(sblVar.b(), str10, 1L, false, false, false, false, false, false);
                                if (zO0) {
                                    j8 = jJ0;
                                    break;
                                } else {
                                    j8 = jJ0;
                                    if (szkVarG1.e < sblVar.g0().h0(str10, z0l.p)) {
                                        break;
                                    }
                                }
                            } else if ("_r".equals(it2.next())) {
                                j8 = jJ0;
                            }
                            i = 1;
                            break;
                        }
                        wzkVarI3.P();
                        wzkVarI3.b0();
                        str11 = rskVar3.a;
                        ual.m(str11);
                        byte[] bArrA2 = wzkVarI3.t.l0().z0(rskVar3).a();
                        contentValues = new ContentValues();
                        contentValues.put("app_id", str11);
                        contentValues.put("name", rskVar3.b);
                        contentValues.put("timestamp", Long.valueOf(rskVar3.d));
                        contentValues.put("metadata_fingerprint", Long.valueOf(j8));
                        contentValues.put("data", bArrA2);
                        contentValues.put("realtime", Integer.valueOf(i));
                        contentValues.put("elapsed_time", Long.valueOf(rskVar3.e));
                        if (wzkVarI3.S0().insert("raw_events", null, contentValues) == -1) {
                            ((f4l) wzkVarI3.q).d().x.b("Failed to insert raw event (got -1). appId", k2l.d0(str11));
                        } else {
                            sblVar.H = 0L;
                        }
                        sblVar.i0().Q0();
                        sblVar.i0().R0();
                        sblVar.O();
                        sblVar.d().F.b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                        return;
                    }
                    try {
                        z = velVar.F;
                        if (z) {
                            pairE0 = this.A.e0(velVar, lzkVarJ);
                            if (TextUtils.isEmpty((CharSequence) pairE0.first) && z) {
                                i7lVarZ.s((String) pairE0.first);
                                Object obj4 = pairE0.second;
                                if (obj4 != null) {
                                    i7lVarZ.t(((Boolean) obj4).booleanValue());
                                }
                                if (rskVar2.b.equals("_fx") || ((String) pairE0.first).equals("00000000-0000-0000-0000-000000000000") || (f0lVarG1 = i0().g1(str4)) == null) {
                                    str7 = str7;
                                    str3 = str3;
                                } else {
                                    n0l n0lVar5 = f0lVarG1.a.y;
                                    f4l.m(n0lVar5);
                                    n0lVar5.P();
                                    if (f0lVarG1.y) {
                                        v(str4, false, null, null);
                                        Bundle bundle3 = new Bundle();
                                        n0l n0lVar6 = f0lVarG1.a.y;
                                        f4l.m(n0lVar6);
                                        n0lVar6.P();
                                        Long l = f0lVarG1.z;
                                        if (l != null) {
                                            bundle3.putLong("_pfo", Math.max(0L, l.longValue()));
                                        }
                                        n0l n0lVar7 = f0lVarG1.a.y;
                                        f4l.m(n0lVar7);
                                        n0lVar7.P();
                                        Long l2 = f0lVarG1.A;
                                        if (l2 != null) {
                                            bundle3.putLong("_uwa", l2.longValue());
                                        }
                                        bundle3.putLong("_r", 1L);
                                        vmbVar2.c(str4, "_fx", bundle3);
                                    } else {
                                        str7 = str7;
                                        str3 = str3;
                                    }
                                }
                            } else {
                                str7 = str7;
                                str3 = str3;
                            }
                        } else {
                            str7 = str7;
                            str3 = str3;
                        }
                        f4lVar.p().b0();
                        String str29 = Build.MODEL;
                        i7lVarZ.k();
                        f4lVar.p().b0();
                        String str210 = Build.VERSION.RELEASE;
                        i7lVarZ.c();
                        ((k7l) i7lVarZ.t).r1(str210);
                        i7lVarZ.m((int) f4lVar.p().d0());
                        i7lVarZ.l(f4lVar.p().e0());
                        i7lVarZ.K(velVar.O);
                        if (f4lVar.b()) {
                            i7lVarZ.o();
                        }
                        f0lVarG2 = i0().g1(str4);
                        if (f0lVarG2 == null) {
                            f0lVarG2 = new f0l(f4lVar, str4);
                            sblVar = this;
                            try {
                                f0lVarG2.J(sblVar.p(lzkVarJ));
                                f0lVarG2.O(velVar.C);
                                f0lVarG2.L(str3);
                                if (lzkVarJ.i(kzkVar)) {
                                    f0lVarG2.M(sblVar.A.g0(velVar, lzkVarJ));
                                }
                                f0lVarG2.e(0L);
                                f0lVarG2.P(0L);
                                f0lVarG2.Q(0L);
                                f0lVarG2.S(str7);
                                f0lVarG2.U(j4);
                                f0lVarG2.V(str6);
                                f0lVarG2.W(j5);
                                f0lVarG2.a(j6);
                                f0lVarG2.d(z3);
                                f0lVarG2.c(j7);
                                if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                                    f0lVarG2.v(j2);
                                    f0lVarG2.w(z2);
                                    f0lVarG2.x(j);
                                }
                                i = 0;
                                sblVar.i0().f0(f0lVarG2, false);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } else {
                            i = 0;
                            sblVar = this;
                        }
                        if (lzkVarJ.i(kzk.u) && !TextUtils.isEmpty(f0lVarG2.I())) {
                            String strI2 = f0lVarG2.I();
                            ual.p(strI2);
                            i7lVarZ.u(strI2);
                        }
                        if (!TextUtils.isEmpty(f0lVarG2.N())) {
                            String strN2 = f0lVarG2.N();
                            ual.p(strN2);
                            i7lVarZ.D(strN2);
                        }
                        listZ0 = sblVar.i0().Z0(str4);
                        i2 = i;
                        while (i2 < listZ0.size()) {
                            c8l c8lVarC2 = e8l.C();
                            String str211 = ((ccl) listZ0.get(i2)).c;
                            c8lVarC2.c();
                            ((e8l) c8lVarC2.t).E(str211);
                            long j16 = ((ccl) listZ0.get(i2)).d;
                            c8lVarC2.c();
                            ((e8l) c8lVarC2.t).D(j16);
                            sblVar.l0().x0(c8lVarC2, ((ccl) listZ0.get(i2)).e);
                            i7lVarZ.S(c8lVarC2);
                            str12 = str18;
                            if (str12.equals(((ccl) listZ0.get(i2)).c)) {
                                n0l n0lVar8 = f0lVarG2.a.y;
                                f4l.m(n0lVar8);
                                n0lVar8.P();
                                if (f0lVarG2.w != 0) {
                                    yblVarL0 = sblVar.l0();
                                    if (TextUtils.isEmpty(str9)) {
                                        str13 = str9;
                                        jJ1 = 0;
                                    } else {
                                        str13 = str9;
                                        jJ1 = yblVarL0.J0(str13.getBytes(StandardCharsets.UTF_8));
                                    }
                                    n0l n0lVar9 = f0lVarG2.a.y;
                                    f4l.m(n0lVar9);
                                    n0lVar9.P();
                                    str18 = str12;
                                    if (jJ1 != f0lVarG2.w) {
                                        i7lVarZ.c();
                                        ((k7l) i7lVarZ.t).e1();
                                    }
                                } else {
                                    str18 = str12;
                                    str13 = str9;
                                }
                            } else {
                                str18 = str12;
                                str13 = str9;
                            }
                            i2++;
                            str9 = str13;
                        }
                        try {
                            wzkVarI2 = sblVar.i0();
                            k7l k7lVar2 = (k7l) i7lVarZ.e();
                            wzkVarI2.P();
                            wzkVarI2.b0();
                            ual.m(k7lVar2.t());
                            byte[] bArrA3 = k7lVar2.a();
                            jJ0 = wzkVarI2.t.l0().J0(bArrA3);
                            ContentValues contentValues3 = new ContentValues();
                            contentValues3.put("app_id", k7lVar2.t());
                            contentValues3.put("metadata_fingerprint", Long.valueOf(jJ0));
                            contentValues3.put("metadata", bArrA3);
                            try {
                                wzkVarI2.S0().insertWithOnConflict("raw_events_metadata", null, contentValues3, 4);
                                wzkVarI3 = sblVar.i0();
                                rskVar3 = rskVar2;
                                it2 = rskVar3.g.q.keySet().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        c4l c4lVarH2 = sblVar.h0();
                                        str10 = rskVar3.a;
                                        zO0 = c4lVarH2.o0(str10, rskVar3.b);
                                        szkVarG1 = sblVar.i0().g0(sblVar.b(), str10, 1L, false, false, false, false, false, false);
                                        if (zO0) {
                                            j8 = jJ0;
                                            break;
                                        } else {
                                            j8 = jJ0;
                                            if (szkVarG1.e < sblVar.g0().h0(str10, z0l.p)) {
                                                break;
                                            }
                                        }
                                    } else if ("_r".equals(it2.next())) {
                                        j8 = jJ0;
                                    }
                                    i = 1;
                                    break;
                                }
                                wzkVarI3.P();
                                wzkVarI3.b0();
                                str11 = rskVar3.a;
                                ual.m(str11);
                                byte[] bArrA4 = wzkVarI3.t.l0().z0(rskVar3).a();
                                contentValues = new ContentValues();
                                contentValues.put("app_id", str11);
                                contentValues.put("name", rskVar3.b);
                                contentValues.put("timestamp", Long.valueOf(rskVar3.d));
                                contentValues.put("metadata_fingerprint", Long.valueOf(j8));
                                contentValues.put("data", bArrA4);
                                contentValues.put("realtime", Integer.valueOf(i));
                                contentValues.put("elapsed_time", Long.valueOf(rskVar3.e));
                                try {
                                    if (wzkVarI3.S0().insert("raw_events", null, contentValues) == -1) {
                                        ((f4l) wzkVarI3.q).d().x.b("Failed to insert raw event (got -1). appId", k2l.d0(str11));
                                    } else {
                                        sblVar.H = 0L;
                                    }
                                } catch (SQLiteException e4) {
                                    ((f4l) wzkVarI3.q).d().x.c(k2l.d0(rskVar3.a), e4, "Error storing raw event. appId");
                                }
                                sblVar.i0().Q0();
                                sblVar.i0().R0();
                                sblVar.O();
                                sblVar.d().F.b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                                return;
                            } catch (SQLiteException e5) {
                                ((f4l) wzkVarI2.q).d().x.c(k2l.d0(k7lVar2.t()), e5, "Error storing raw event metadata. appId");
                                throw e5;
                            }
                        } catch (IOException e6) {
                            sblVar.d().x.c(k2l.d0(i7lVarZ.o()), e6, "Data loss. Failed to insert raw event metadata. appId");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sblVar = this;
                    }
                    sblVar.i0().R0();
                    throw th;
                }
                if (jIntValue % 1000 == 1) {
                    d().x.c(k2l.d0(str4), Long.valueOf(j3), "Data loss. Too many events logged. appId, count");
                }
                if (zJ0 && g0().j0(str4, z0l.X0)) {
                    i0().K0(1L, 0L, str4, "event_dropped_count", "quota_exceeded");
                }
                i0().Q0();
            } else {
                if (z4) {
                    z4 = true;
                    strF = wskVar.f();
                    j2 = j10;
                    bundle = wskVar.q;
                    if (z4) {
                        dDoubleValue = wskVar.e().doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = bundle.getLong("value") * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d) {
                        }
                        d().A.c(k2l.d0(str15), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                        i0().Q0();
                    } else {
                        jRound = bundle.getLong("value");
                    }
                    if (TextUtils.isEmpty(strF)) {
                        upperCase = strF.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            strConcat = "_ltv_".concat(upperCase);
                            cclVarY0 = i0().Y0(str15, strConcat);
                            if (cclVarY0 != null) {
                                obj = cclVarY0.e;
                                if (obj instanceof Long) {
                                    long jLongValue2 = ((Long) obj).longValue();
                                    String str212 = itkVarB.u;
                                    e().getClass();
                                    str = "_err";
                                    cclVar = new ccl(str15, str212, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue2 + jRound));
                                    str3 = str16;
                                } else {
                                    long j17 = jRound;
                                    str = "_err";
                                    wzkVarI0 = i0();
                                    int iH2 = g0().h0(str15, z0l.d0) - 1;
                                    ual.m(str15);
                                    wzkVarI0.P();
                                    wzkVarI0.b0();
                                    str2 = strConcat;
                                    wzkVarI0.S0().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str15, str15, String.valueOf(iH2)});
                                    String str213 = itkVarB.u;
                                    e().getClass();
                                    str3 = str16;
                                    cclVar = new ccl(str15, str213, str2, System.currentTimeMillis(), Long.valueOf(j17));
                                }
                            } else {
                                long j18 = jRound;
                                str = "_err";
                                wzkVarI0 = i0();
                                int iH3 = g0().h0(str15, z0l.d0) - 1;
                                ual.m(str15);
                                wzkVarI0.P();
                                wzkVarI0.b0();
                                str2 = strConcat;
                                wzkVarI0.S0().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str15, str15, String.valueOf(iH3)});
                                String str214 = itkVarB.u;
                                e().getClass();
                                str3 = str16;
                                cclVar = new ccl(str15, str214, str2, System.currentTimeMillis(), Long.valueOf(j18));
                            }
                            if (!i0().X0(cclVar)) {
                                d().x.d("Too many unique user properties are set. Ignoring user property. appId", k2l.d0(str15), f4lVar3.B.c(cclVar.c), cclVar.e);
                                m0();
                                str15 = str15;
                                gcl.t0(vmbVar3, str15, 9, null, null, 0);
                                vmbVar = vmbVar3;
                            }
                        }
                        vmbVar = vmbVar3;
                    }
                    zE1 = gcl.e1(str20);
                    zEquals = str.equals(str20);
                    m0();
                    if (wskVar == null) {
                        length = 0;
                    } else {
                        it = wskVar.q.keySet().iterator();
                        length = 0;
                        while (it.hasNext()) {
                            objD = wskVar.d(it.next());
                            if (objD instanceof Parcelable[]) {
                                length += (long) ((Parcelable[]) objD).length;
                            }
                        }
                    }
                    str4 = str15;
                    vmbVar2 = vmbVar;
                    szkVarG0 = i0().g0(b(), str4, length + 1, true, zE1, false, zEquals, false, false);
                    j3 = szkVarG0.b;
                    g0();
                    jIntValue = j3 - ((long) ((Integer) z0l.l.a(null)).intValue());
                    if (jIntValue <= 0) {
                        if (zE1) {
                            long j19 = szkVarG0.a;
                            g0();
                            jIntValue2 = j19 - ((long) ((Integer) z0l.n.a(null)).intValue());
                            if (jIntValue2 > 0) {
                                if (jIntValue2 % 1000 == 1) {
                                    d().x.c(k2l.d0(str4), Long.valueOf(szkVarG0.a), "Data loss. Too many public events logged. appId, count");
                                }
                                m0();
                                gcl.t0(vmbVar2, str4, 16, "_ev", itkVarB.q, 0);
                                if (zJ0) {
                                    i0().K0(1L, 0L, str4, "event_dropped_count", "quota_exceeded");
                                }
                                i0().Q0();
                            }
                        }
                        if (zEquals) {
                            jMax = szkVarG0.d - ((long) Math.max(0, Math.min(1000000, g0().h0(str4, z0l.m))));
                            if (jMax > 0) {
                                if (jMax == 1) {
                                    d().x.c(k2l.d0(str4), Long.valueOf(szkVarG0.d), "Too many error events logged. appId, count");
                                }
                                i0().Q0();
                            }
                        }
                        bundleI = wskVar.i();
                        m0().s0(bundleI, "_o", itkVarB.u);
                        if (m0().H0(str4, velVar.T)) {
                            m0().s0(bundleI, "_dbg", 1L);
                            m0().s0(bundleI, "_r", 1L);
                        }
                        if ("_s".equals(str20)) {
                            obj2 = cclVarY1.e;
                            if (obj2 instanceof Long) {
                                m0().s0(bundleI, "_sno", obj2);
                            }
                        }
                        wzkVarI1 = i0();
                        ual.m(str4);
                        wzkVarI1.P();
                        wzkVarI1.b0();
                        jDelete = wzkVarI1.S0().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, ((f4l) wzkVarI1.q).v.h0(str4, z0l.q))))});
                        if (jDelete > 0) {
                            d().A.c(k2l.d0(str4), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                        }
                        f4lVar = this.E;
                        rskVar = new rsk(f4lVar, itkVarB.u, str4, itkVarB.q, itkVarB.v, itkVarB.w, 0L, bundleI);
                        wzk wzkVarI5 = i0();
                        str5 = rskVar.b;
                        tskVarT0 = wzkVarI5.T0(str4, str5);
                        if (tskVarT0 == null) {
                            jF0 = i0().F0(str4);
                            zrkVarG0 = g0();
                            zrkVarG0.getClass();
                            x0lVar = z0l.g0;
                            if (jF0 >= Math.max(Math.min(zrkVarG0.h0(str4, x0lVar), 2000), 500)) {
                            }
                            tskVar = new tsk(str4, str5, 0L, 0L, 0L, rskVar.d, 0L, null, null, null, null);
                            rskVar2 = rskVar;
                        } else {
                            rsk rskVarA2 = rskVar.a(f4lVar, tskVarT0.f);
                            tsk tskVarA2 = tskVarT0.a(rskVarA2.d);
                            rskVar2 = rskVarA2;
                            tskVar = tskVarA2;
                        }
                        i0().z0("events", tskVar);
                        g().P();
                        n0();
                        String str215 = rskVar2.a;
                        ual.m(str215);
                        ual.k(str215.equals(str4));
                        i7lVarZ = k7l.Z();
                        i7lVarZ.z();
                        i7lVarZ.j();
                        if (!TextUtils.isEmpty(str4)) {
                            i7lVarZ.p(str4);
                        }
                        str6 = velVar.v;
                        if (!TextUtils.isEmpty(str6)) {
                            i7lVarZ.n(str6);
                        }
                        str7 = velVar.u;
                        if (!TextUtils.isEmpty(str7)) {
                            i7lVarZ.q(str7);
                        }
                        str8 = velVar.M;
                        if (!TextUtils.isEmpty(str8)) {
                            i7lVarZ.J(str8);
                        }
                        str9 = str8;
                        j4 = velVar.B;
                        if (j4 != -2147483648L) {
                            i7lVarZ.E((int) j4);
                        }
                        j5 = velVar.w;
                        i7lVarZ.r(j5);
                        if (!TextUtils.isEmpty(str3)) {
                            i7lVarZ.B(str3);
                        }
                        ual.p(str4);
                        lzk lzkVarA2 = a(str4);
                        String str216 = velVar.K;
                        i7lVarZ.I(lzkVarA2.j(lzk.c(100, str216)).f());
                        j6 = velVar.x;
                        if (j6 != 0) {
                            i7lVarZ.v(j6);
                        }
                        j7 = velVar.I;
                        i7lVarZ.H(j7);
                        g0();
                        i7lVarZ.A(bqk.a());
                        lzkVarJ = a(str4).j(lzk.c(100, str216));
                        kzkVar = kzk.t;
                        if (!lzkVarJ.i(kzkVar)) {
                            str7 = str7;
                            str3 = str3;
                            f4lVar.p().b0();
                            String str217 = Build.MODEL;
                            i7lVarZ.k();
                            f4lVar.p().b0();
                            String str218 = Build.VERSION.RELEASE;
                            i7lVarZ.c();
                            ((k7l) i7lVarZ.t).r1(str218);
                            i7lVarZ.m((int) f4lVar.p().d0());
                            i7lVarZ.l(f4lVar.p().e0());
                            i7lVarZ.K(velVar.O);
                            if (f4lVar.b()) {
                                i7lVarZ.o();
                            }
                            f0lVarG2 = i0().g1(str4);
                            if (f0lVarG2 == null) {
                                f0lVarG2 = new f0l(f4lVar, str4);
                                sblVar = this;
                                f0lVarG2.J(sblVar.p(lzkVarJ));
                                f0lVarG2.O(velVar.C);
                                f0lVarG2.L(str3);
                                if (lzkVarJ.i(kzkVar)) {
                                    f0lVarG2.M(sblVar.A.g0(velVar, lzkVarJ));
                                }
                                f0lVarG2.e(0L);
                                f0lVarG2.P(0L);
                                f0lVarG2.Q(0L);
                                f0lVarG2.S(str7);
                                f0lVarG2.U(j4);
                                f0lVarG2.V(str6);
                                f0lVarG2.W(j5);
                                f0lVarG2.a(j6);
                                f0lVarG2.d(z3);
                                f0lVarG2.c(j7);
                                if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                                    f0lVarG2.v(j2);
                                    f0lVarG2.w(z2);
                                    f0lVarG2.x(j);
                                }
                                i = 0;
                                sblVar.i0().f0(f0lVarG2, false);
                            } else {
                                i = 0;
                                sblVar = this;
                            }
                            if (lzkVarJ.i(kzk.u)) {
                                String strI3 = f0lVarG2.I();
                                ual.p(strI3);
                                i7lVarZ.u(strI3);
                            }
                            if (!TextUtils.isEmpty(f0lVarG2.N())) {
                                String strN3 = f0lVarG2.N();
                                ual.p(strN3);
                                i7lVarZ.D(strN3);
                            }
                            listZ0 = sblVar.i0().Z0(str4);
                            i2 = i;
                            while (i2 < listZ0.size()) {
                                c8l c8lVarC3 = e8l.C();
                                String str219 = ((ccl) listZ0.get(i2)).c;
                                c8lVarC3.c();
                                ((e8l) c8lVarC3.t).E(str219);
                                long j110 = ((ccl) listZ0.get(i2)).d;
                                c8lVarC3.c();
                                ((e8l) c8lVarC3.t).D(j110);
                                sblVar.l0().x0(c8lVarC3, ((ccl) listZ0.get(i2)).e);
                                i7lVarZ.S(c8lVarC3);
                                str12 = str18;
                                if (str12.equals(((ccl) listZ0.get(i2)).c)) {
                                    n0l n0lVar10 = f0lVarG2.a.y;
                                    f4l.m(n0lVar10);
                                    n0lVar10.P();
                                    if (f0lVarG2.w != 0) {
                                        yblVarL0 = sblVar.l0();
                                        if (TextUtils.isEmpty(str9)) {
                                            str13 = str9;
                                            jJ1 = 0;
                                        } else {
                                            str13 = str9;
                                            jJ1 = yblVarL0.J0(str13.getBytes(StandardCharsets.UTF_8));
                                        }
                                        n0l n0lVar11 = f0lVarG2.a.y;
                                        f4l.m(n0lVar11);
                                        n0lVar11.P();
                                        str18 = str12;
                                        if (jJ1 != f0lVarG2.w) {
                                            i7lVarZ.c();
                                            ((k7l) i7lVarZ.t).e1();
                                        }
                                    } else {
                                        str18 = str12;
                                        str13 = str9;
                                    }
                                } else {
                                    str18 = str12;
                                    str13 = str9;
                                }
                                i2++;
                                str9 = str13;
                            }
                            wzkVarI2 = sblVar.i0();
                            k7l k7lVar3 = (k7l) i7lVarZ.e();
                            wzkVarI2.P();
                            wzkVarI2.b0();
                            ual.m(k7lVar3.t());
                            byte[] bArrA5 = k7lVar3.a();
                            jJ0 = wzkVarI2.t.l0().J0(bArrA5);
                            ContentValues contentValues4 = new ContentValues();
                            contentValues4.put("app_id", k7lVar3.t());
                            contentValues4.put("metadata_fingerprint", Long.valueOf(jJ0));
                            contentValues4.put("metadata", bArrA5);
                            wzkVarI2.S0().insertWithOnConflict("raw_events_metadata", null, contentValues4, 4);
                            wzkVarI3 = sblVar.i0();
                            rskVar3 = rskVar2;
                            it2 = rskVar3.g.q.keySet().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    c4l c4lVarH3 = sblVar.h0();
                                    str10 = rskVar3.a;
                                    zO0 = c4lVarH3.o0(str10, rskVar3.b);
                                    szkVarG1 = sblVar.i0().g0(sblVar.b(), str10, 1L, false, false, false, false, false, false);
                                    if (zO0) {
                                        j8 = jJ0;
                                        break;
                                    } else {
                                        j8 = jJ0;
                                        if (szkVarG1.e < sblVar.g0().h0(str10, z0l.p)) {
                                            break;
                                        }
                                    }
                                } else if ("_r".equals(it2.next())) {
                                    j8 = jJ0;
                                }
                                i = 1;
                                break;
                            }
                            wzkVarI3.P();
                            wzkVarI3.b0();
                            str11 = rskVar3.a;
                            ual.m(str11);
                            byte[] bArrA6 = wzkVarI3.t.l0().z0(rskVar3).a();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str11);
                            contentValues.put("name", rskVar3.b);
                            contentValues.put("timestamp", Long.valueOf(rskVar3.d));
                            contentValues.put("metadata_fingerprint", Long.valueOf(j8));
                            contentValues.put("data", bArrA6);
                            contentValues.put("realtime", Integer.valueOf(i));
                            contentValues.put("elapsed_time", Long.valueOf(rskVar3.e));
                            if (wzkVarI3.S0().insert("raw_events", null, contentValues) == -1) {
                                ((f4l) wzkVarI3.q).d().x.b("Failed to insert raw event (got -1). appId", k2l.d0(str11));
                            } else {
                                sblVar.H = 0L;
                            }
                            sblVar.i0().Q0();
                            sblVar.i0().R0();
                            sblVar.O();
                            sblVar.d().F.b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                            return;
                        }
                        z = velVar.F;
                        if (z) {
                            pairE0 = this.A.e0(velVar, lzkVarJ);
                            if (TextUtils.isEmpty((CharSequence) pairE0.first)) {
                                str7 = str7;
                                str3 = str3;
                            } else {
                                str7 = str7;
                                str3 = str3;
                            }
                        } else {
                            str7 = str7;
                            str3 = str3;
                        }
                        f4lVar.p().b0();
                        String str2110 = Build.MODEL;
                        i7lVarZ.k();
                        f4lVar.p().b0();
                        String str2111 = Build.VERSION.RELEASE;
                        i7lVarZ.c();
                        ((k7l) i7lVarZ.t).r1(str2111);
                        i7lVarZ.m((int) f4lVar.p().d0());
                        i7lVarZ.l(f4lVar.p().e0());
                        i7lVarZ.K(velVar.O);
                        if (f4lVar.b()) {
                            i7lVarZ.o();
                        }
                        f0lVarG2 = i0().g1(str4);
                        if (f0lVarG2 == null) {
                            f0lVarG2 = new f0l(f4lVar, str4);
                            sblVar = this;
                            f0lVarG2.J(sblVar.p(lzkVarJ));
                            f0lVarG2.O(velVar.C);
                            f0lVarG2.L(str3);
                            if (lzkVarJ.i(kzkVar)) {
                                f0lVarG2.M(sblVar.A.g0(velVar, lzkVarJ));
                            }
                            f0lVarG2.e(0L);
                            f0lVarG2.P(0L);
                            f0lVarG2.Q(0L);
                            f0lVarG2.S(str7);
                            f0lVarG2.U(j4);
                            f0lVarG2.V(str6);
                            f0lVarG2.W(j5);
                            f0lVarG2.a(j6);
                            f0lVarG2.d(z3);
                            f0lVarG2.c(j7);
                            if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                                f0lVarG2.v(j2);
                                f0lVarG2.w(z2);
                                f0lVarG2.x(j);
                            }
                            i = 0;
                            sblVar.i0().f0(f0lVarG2, false);
                        } else {
                            i = 0;
                            sblVar = this;
                        }
                        if (lzkVarJ.i(kzk.u)) {
                            String strI4 = f0lVarG2.I();
                            ual.p(strI4);
                            i7lVarZ.u(strI4);
                        }
                        if (!TextUtils.isEmpty(f0lVarG2.N())) {
                            String strN4 = f0lVarG2.N();
                            ual.p(strN4);
                            i7lVarZ.D(strN4);
                        }
                        listZ0 = sblVar.i0().Z0(str4);
                        i2 = i;
                        while (i2 < listZ0.size()) {
                            c8l c8lVarC4 = e8l.C();
                            String str2112 = ((ccl) listZ0.get(i2)).c;
                            c8lVarC4.c();
                            ((e8l) c8lVarC4.t).E(str2112);
                            long j111 = ((ccl) listZ0.get(i2)).d;
                            c8lVarC4.c();
                            ((e8l) c8lVarC4.t).D(j111);
                            sblVar.l0().x0(c8lVarC4, ((ccl) listZ0.get(i2)).e);
                            i7lVarZ.S(c8lVarC4);
                            str12 = str18;
                            if (str12.equals(((ccl) listZ0.get(i2)).c)) {
                                n0l n0lVar12 = f0lVarG2.a.y;
                                f4l.m(n0lVar12);
                                n0lVar12.P();
                                if (f0lVarG2.w != 0) {
                                    yblVarL0 = sblVar.l0();
                                    if (TextUtils.isEmpty(str9)) {
                                        str13 = str9;
                                        jJ1 = 0;
                                    } else {
                                        str13 = str9;
                                        jJ1 = yblVarL0.J0(str13.getBytes(StandardCharsets.UTF_8));
                                    }
                                    n0l n0lVar13 = f0lVarG2.a.y;
                                    f4l.m(n0lVar13);
                                    n0lVar13.P();
                                    str18 = str12;
                                    if (jJ1 != f0lVarG2.w) {
                                        i7lVarZ.c();
                                        ((k7l) i7lVarZ.t).e1();
                                    }
                                } else {
                                    str18 = str12;
                                    str13 = str9;
                                }
                            } else {
                                str18 = str12;
                                str13 = str9;
                            }
                            i2++;
                            str9 = str13;
                        }
                        wzkVarI2 = sblVar.i0();
                        k7l k7lVar4 = (k7l) i7lVarZ.e();
                        wzkVarI2.P();
                        wzkVarI2.b0();
                        ual.m(k7lVar4.t());
                        byte[] bArrA7 = k7lVar4.a();
                        jJ0 = wzkVarI2.t.l0().J0(bArrA7);
                        ContentValues contentValues5 = new ContentValues();
                        contentValues5.put("app_id", k7lVar4.t());
                        contentValues5.put("metadata_fingerprint", Long.valueOf(jJ0));
                        contentValues5.put("metadata", bArrA7);
                        wzkVarI2.S0().insertWithOnConflict("raw_events_metadata", null, contentValues5, 4);
                        wzkVarI3 = sblVar.i0();
                        rskVar3 = rskVar2;
                        it2 = rskVar3.g.q.keySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                c4l c4lVarH4 = sblVar.h0();
                                str10 = rskVar3.a;
                                zO0 = c4lVarH4.o0(str10, rskVar3.b);
                                szkVarG1 = sblVar.i0().g0(sblVar.b(), str10, 1L, false, false, false, false, false, false);
                                if (zO0) {
                                    j8 = jJ0;
                                    break;
                                } else {
                                    j8 = jJ0;
                                    if (szkVarG1.e < sblVar.g0().h0(str10, z0l.p)) {
                                        break;
                                    }
                                }
                            } else if ("_r".equals(it2.next())) {
                                j8 = jJ0;
                            }
                            i = 1;
                            break;
                        }
                        wzkVarI3.P();
                        wzkVarI3.b0();
                        str11 = rskVar3.a;
                        ual.m(str11);
                        byte[] bArrA8 = wzkVarI3.t.l0().z0(rskVar3).a();
                        contentValues = new ContentValues();
                        contentValues.put("app_id", str11);
                        contentValues.put("name", rskVar3.b);
                        contentValues.put("timestamp", Long.valueOf(rskVar3.d));
                        contentValues.put("metadata_fingerprint", Long.valueOf(j8));
                        contentValues.put("data", bArrA8);
                        contentValues.put("realtime", Integer.valueOf(i));
                        contentValues.put("elapsed_time", Long.valueOf(rskVar3.e));
                        if (wzkVarI3.S0().insert("raw_events", null, contentValues) == -1) {
                            ((f4l) wzkVarI3.q).d().x.b("Failed to insert raw event (got -1). appId", k2l.d0(str11));
                        } else {
                            sblVar.H = 0L;
                        }
                        sblVar.i0().Q0();
                        sblVar.i0().R0();
                        sblVar.O();
                        sblVar.d().F.b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                        return;
                        sblVar.i0().R0();
                        throw th;
                    }
                    if (jIntValue % 1000 == 1) {
                        d().x.c(k2l.d0(str4), Long.valueOf(j3), "Data loss. Too many events logged. appId, count");
                    }
                    if (zJ0) {
                        i0().K0(1L, 0L, str4, "event_dropped_count", "quota_exceeded");
                    }
                    i0().Q0();
                } else {
                    j2 = j10;
                }
                z3 = z3;
                str3 = str16;
                str = "_err";
                vmbVar = vmbVar3;
                zE1 = gcl.e1(str20);
                zEquals = str.equals(str20);
                m0();
                if (wskVar == null) {
                    length = 0;
                } else {
                    it = wskVar.q.keySet().iterator();
                    length = 0;
                    while (it.hasNext()) {
                        objD = wskVar.d(it.next());
                        if (objD instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objD).length;
                        }
                    }
                }
                str4 = str15;
                vmbVar2 = vmbVar;
                szkVarG0 = i0().g0(b(), str4, length + 1, true, zE1, false, zEquals, false, false);
                j3 = szkVarG0.b;
                g0();
                jIntValue = j3 - ((long) ((Integer) z0l.l.a(null)).intValue());
                if (jIntValue <= 0) {
                    if (zE1) {
                        long j112 = szkVarG0.a;
                        g0();
                        jIntValue2 = j112 - ((long) ((Integer) z0l.n.a(null)).intValue());
                        if (jIntValue2 > 0) {
                            if (jIntValue2 % 1000 == 1) {
                                d().x.c(k2l.d0(str4), Long.valueOf(szkVarG0.a), "Data loss. Too many public events logged. appId, count");
                            }
                            m0();
                            gcl.t0(vmbVar2, str4, 16, "_ev", itkVarB.q, 0);
                            if (zJ0) {
                                i0().K0(1L, 0L, str4, "event_dropped_count", "quota_exceeded");
                            }
                            i0().Q0();
                        }
                    }
                    if (zEquals) {
                        jMax = szkVarG0.d - ((long) Math.max(0, Math.min(1000000, g0().h0(str4, z0l.m))));
                        if (jMax > 0) {
                            if (jMax == 1) {
                                d().x.c(k2l.d0(str4), Long.valueOf(szkVarG0.d), "Too many error events logged. appId, count");
                            }
                            i0().Q0();
                        }
                    }
                    bundleI = wskVar.i();
                    m0().s0(bundleI, "_o", itkVarB.u);
                    if (m0().H0(str4, velVar.T)) {
                        m0().s0(bundleI, "_dbg", 1L);
                        m0().s0(bundleI, "_r", 1L);
                    }
                    if ("_s".equals(str20)) {
                        obj2 = cclVarY1.e;
                        if (obj2 instanceof Long) {
                            m0().s0(bundleI, "_sno", obj2);
                        }
                    }
                    wzkVarI1 = i0();
                    ual.m(str4);
                    wzkVarI1.P();
                    wzkVarI1.b0();
                    jDelete = wzkVarI1.S0().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str4, String.valueOf(Math.max(0, Math.min(1000000, ((f4l) wzkVarI1.q).v.h0(str4, z0l.q))))});
                    if (jDelete > 0) {
                        d().A.c(k2l.d0(str4), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    f4lVar = this.E;
                    rskVar = new rsk(f4lVar, itkVarB.u, str4, itkVarB.q, itkVarB.v, itkVarB.w, 0L, bundleI);
                    wzk wzkVarI6 = i0();
                    str5 = rskVar.b;
                    tskVarT0 = wzkVarI6.T0(str4, str5);
                    if (tskVarT0 == null) {
                        jF0 = i0().F0(str4);
                        zrkVarG0 = g0();
                        zrkVarG0.getClass();
                        x0lVar = z0l.g0;
                        if (jF0 >= Math.max(Math.min(zrkVarG0.h0(str4, x0lVar), 2000), 500)) {
                        }
                        tskVar = new tsk(str4, str5, 0L, 0L, 0L, rskVar.d, 0L, null, null, null, null);
                        rskVar2 = rskVar;
                    } else {
                        rsk rskVarA3 = rskVar.a(f4lVar, tskVarT0.f);
                        tsk tskVarA3 = tskVarT0.a(rskVarA3.d);
                        rskVar2 = rskVarA3;
                        tskVar = tskVarA3;
                    }
                    i0().z0("events", tskVar);
                    g().P();
                    n0();
                    String str2113 = rskVar2.a;
                    ual.m(str2113);
                    ual.k(str2113.equals(str4));
                    i7lVarZ = k7l.Z();
                    i7lVarZ.z();
                    i7lVarZ.j();
                    if (!TextUtils.isEmpty(str4)) {
                        i7lVarZ.p(str4);
                    }
                    str6 = velVar.v;
                    if (!TextUtils.isEmpty(str6)) {
                        i7lVarZ.n(str6);
                    }
                    str7 = velVar.u;
                    if (!TextUtils.isEmpty(str7)) {
                        i7lVarZ.q(str7);
                    }
                    str8 = velVar.M;
                    if (!TextUtils.isEmpty(str8)) {
                        i7lVarZ.J(str8);
                    }
                    str9 = str8;
                    j4 = velVar.B;
                    if (j4 != -2147483648L) {
                        i7lVarZ.E((int) j4);
                    }
                    j5 = velVar.w;
                    i7lVarZ.r(j5);
                    if (!TextUtils.isEmpty(str3)) {
                        i7lVarZ.B(str3);
                    }
                    ual.p(str4);
                    lzk lzkVarA3 = a(str4);
                    String str2114 = velVar.K;
                    i7lVarZ.I(lzkVarA3.j(lzk.c(100, str2114)).f());
                    j6 = velVar.x;
                    if (j6 != 0) {
                        i7lVarZ.v(j6);
                    }
                    j7 = velVar.I;
                    i7lVarZ.H(j7);
                    g0();
                    i7lVarZ.A(bqk.a());
                    lzkVarJ = a(str4).j(lzk.c(100, str2114));
                    kzkVar = kzk.t;
                    if (!lzkVarJ.i(kzkVar)) {
                        str7 = str7;
                        str3 = str3;
                        f4lVar.p().b0();
                        String str2115 = Build.MODEL;
                        i7lVarZ.k();
                        f4lVar.p().b0();
                        String str2116 = Build.VERSION.RELEASE;
                        i7lVarZ.c();
                        ((k7l) i7lVarZ.t).r1(str2116);
                        i7lVarZ.m((int) f4lVar.p().d0());
                        i7lVarZ.l(f4lVar.p().e0());
                        i7lVarZ.K(velVar.O);
                        if (f4lVar.b()) {
                            i7lVarZ.o();
                        }
                        f0lVarG2 = i0().g1(str4);
                        if (f0lVarG2 == null) {
                            f0lVarG2 = new f0l(f4lVar, str4);
                            sblVar = this;
                            f0lVarG2.J(sblVar.p(lzkVarJ));
                            f0lVarG2.O(velVar.C);
                            f0lVarG2.L(str3);
                            if (lzkVarJ.i(kzkVar)) {
                                f0lVarG2.M(sblVar.A.g0(velVar, lzkVarJ));
                            }
                            f0lVarG2.e(0L);
                            f0lVarG2.P(0L);
                            f0lVarG2.Q(0L);
                            f0lVarG2.S(str7);
                            f0lVarG2.U(j4);
                            f0lVarG2.V(str6);
                            f0lVarG2.W(j5);
                            f0lVarG2.a(j6);
                            f0lVarG2.d(z3);
                            f0lVarG2.c(j7);
                            if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                                f0lVarG2.v(j2);
                                f0lVarG2.w(z2);
                                f0lVarG2.x(j);
                            }
                            i = 0;
                            sblVar.i0().f0(f0lVarG2, false);
                        } else {
                            i = 0;
                            sblVar = this;
                        }
                        if (lzkVarJ.i(kzk.u)) {
                            String strI5 = f0lVarG2.I();
                            ual.p(strI5);
                            i7lVarZ.u(strI5);
                        }
                        if (!TextUtils.isEmpty(f0lVarG2.N())) {
                            String strN5 = f0lVarG2.N();
                            ual.p(strN5);
                            i7lVarZ.D(strN5);
                        }
                        listZ0 = sblVar.i0().Z0(str4);
                        i2 = i;
                        while (i2 < listZ0.size()) {
                            c8l c8lVarC5 = e8l.C();
                            String str2117 = ((ccl) listZ0.get(i2)).c;
                            c8lVarC5.c();
                            ((e8l) c8lVarC5.t).E(str2117);
                            long j113 = ((ccl) listZ0.get(i2)).d;
                            c8lVarC5.c();
                            ((e8l) c8lVarC5.t).D(j113);
                            sblVar.l0().x0(c8lVarC5, ((ccl) listZ0.get(i2)).e);
                            i7lVarZ.S(c8lVarC5);
                            str12 = str18;
                            if (str12.equals(((ccl) listZ0.get(i2)).c)) {
                                n0l n0lVar14 = f0lVarG2.a.y;
                                f4l.m(n0lVar14);
                                n0lVar14.P();
                                if (f0lVarG2.w != 0) {
                                    yblVarL0 = sblVar.l0();
                                    if (TextUtils.isEmpty(str9)) {
                                        str13 = str9;
                                        jJ1 = 0;
                                    } else {
                                        str13 = str9;
                                        jJ1 = yblVarL0.J0(str13.getBytes(StandardCharsets.UTF_8));
                                    }
                                    n0l n0lVar15 = f0lVarG2.a.y;
                                    f4l.m(n0lVar15);
                                    n0lVar15.P();
                                    str18 = str12;
                                    if (jJ1 != f0lVarG2.w) {
                                        i7lVarZ.c();
                                        ((k7l) i7lVarZ.t).e1();
                                    }
                                } else {
                                    str18 = str12;
                                    str13 = str9;
                                }
                            } else {
                                str18 = str12;
                                str13 = str9;
                            }
                            i2++;
                            str9 = str13;
                        }
                        wzkVarI2 = sblVar.i0();
                        k7l k7lVar5 = (k7l) i7lVarZ.e();
                        wzkVarI2.P();
                        wzkVarI2.b0();
                        ual.m(k7lVar5.t());
                        byte[] bArrA9 = k7lVar5.a();
                        jJ0 = wzkVarI2.t.l0().J0(bArrA9);
                        ContentValues contentValues6 = new ContentValues();
                        contentValues6.put("app_id", k7lVar5.t());
                        contentValues6.put("metadata_fingerprint", Long.valueOf(jJ0));
                        contentValues6.put("metadata", bArrA9);
                        wzkVarI2.S0().insertWithOnConflict("raw_events_metadata", null, contentValues6, 4);
                        wzkVarI3 = sblVar.i0();
                        rskVar3 = rskVar2;
                        it2 = rskVar3.g.q.keySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                c4l c4lVarH5 = sblVar.h0();
                                str10 = rskVar3.a;
                                zO0 = c4lVarH5.o0(str10, rskVar3.b);
                                szkVarG1 = sblVar.i0().g0(sblVar.b(), str10, 1L, false, false, false, false, false, false);
                                if (zO0) {
                                    j8 = jJ0;
                                    break;
                                } else {
                                    j8 = jJ0;
                                    if (szkVarG1.e < sblVar.g0().h0(str10, z0l.p)) {
                                        break;
                                    }
                                }
                            } else if ("_r".equals(it2.next())) {
                                j8 = jJ0;
                            }
                            i = 1;
                            break;
                        }
                        wzkVarI3.P();
                        wzkVarI3.b0();
                        str11 = rskVar3.a;
                        ual.m(str11);
                        byte[] bArrA10 = wzkVarI3.t.l0().z0(rskVar3).a();
                        contentValues = new ContentValues();
                        contentValues.put("app_id", str11);
                        contentValues.put("name", rskVar3.b);
                        contentValues.put("timestamp", Long.valueOf(rskVar3.d));
                        contentValues.put("metadata_fingerprint", Long.valueOf(j8));
                        contentValues.put("data", bArrA10);
                        contentValues.put("realtime", Integer.valueOf(i));
                        contentValues.put("elapsed_time", Long.valueOf(rskVar3.e));
                        if (wzkVarI3.S0().insert("raw_events", null, contentValues) == -1) {
                            ((f4l) wzkVarI3.q).d().x.b("Failed to insert raw event (got -1). appId", k2l.d0(str11));
                        } else {
                            sblVar.H = 0L;
                        }
                        sblVar.i0().Q0();
                        sblVar.i0().R0();
                        sblVar.O();
                        sblVar.d().F.b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                        return;
                    }
                    z = velVar.F;
                    if (z) {
                        pairE0 = this.A.e0(velVar, lzkVarJ);
                        if (TextUtils.isEmpty((CharSequence) pairE0.first)) {
                            str7 = str7;
                            str3 = str3;
                        } else {
                            str7 = str7;
                            str3 = str3;
                        }
                    } else {
                        str7 = str7;
                        str3 = str3;
                    }
                    f4lVar.p().b0();
                    String str2118 = Build.MODEL;
                    i7lVarZ.k();
                    f4lVar.p().b0();
                    String str2119 = Build.VERSION.RELEASE;
                    i7lVarZ.c();
                    ((k7l) i7lVarZ.t).r1(str2119);
                    i7lVarZ.m((int) f4lVar.p().d0());
                    i7lVarZ.l(f4lVar.p().e0());
                    i7lVarZ.K(velVar.O);
                    if (f4lVar.b()) {
                        i7lVarZ.o();
                    }
                    f0lVarG2 = i0().g1(str4);
                    if (f0lVarG2 == null) {
                        f0lVarG2 = new f0l(f4lVar, str4);
                        sblVar = this;
                        f0lVarG2.J(sblVar.p(lzkVarJ));
                        f0lVarG2.O(velVar.C);
                        f0lVarG2.L(str3);
                        if (lzkVarJ.i(kzkVar)) {
                            f0lVarG2.M(sblVar.A.g0(velVar, lzkVarJ));
                        }
                        f0lVarG2.e(0L);
                        f0lVarG2.P(0L);
                        f0lVarG2.Q(0L);
                        f0lVarG2.S(str7);
                        f0lVarG2.U(j4);
                        f0lVarG2.V(str6);
                        f0lVarG2.W(j5);
                        f0lVarG2.a(j6);
                        f0lVarG2.d(z3);
                        f0lVarG2.c(j7);
                        if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                            f0lVarG2.v(j2);
                            f0lVarG2.w(z2);
                            f0lVarG2.x(j);
                        }
                        i = 0;
                        sblVar.i0().f0(f0lVarG2, false);
                    } else {
                        i = 0;
                        sblVar = this;
                    }
                    if (lzkVarJ.i(kzk.u)) {
                        String strI6 = f0lVarG2.I();
                        ual.p(strI6);
                        i7lVarZ.u(strI6);
                    }
                    if (!TextUtils.isEmpty(f0lVarG2.N())) {
                        String strN6 = f0lVarG2.N();
                        ual.p(strN6);
                        i7lVarZ.D(strN6);
                    }
                    listZ0 = sblVar.i0().Z0(str4);
                    i2 = i;
                    while (i2 < listZ0.size()) {
                        c8l c8lVarC6 = e8l.C();
                        String str21110 = ((ccl) listZ0.get(i2)).c;
                        c8lVarC6.c();
                        ((e8l) c8lVarC6.t).E(str21110);
                        long j114 = ((ccl) listZ0.get(i2)).d;
                        c8lVarC6.c();
                        ((e8l) c8lVarC6.t).D(j114);
                        sblVar.l0().x0(c8lVarC6, ((ccl) listZ0.get(i2)).e);
                        i7lVarZ.S(c8lVarC6);
                        str12 = str18;
                        if (str12.equals(((ccl) listZ0.get(i2)).c)) {
                            n0l n0lVar16 = f0lVarG2.a.y;
                            f4l.m(n0lVar16);
                            n0lVar16.P();
                            if (f0lVarG2.w != 0) {
                                yblVarL0 = sblVar.l0();
                                if (TextUtils.isEmpty(str9)) {
                                    str13 = str9;
                                    jJ1 = 0;
                                } else {
                                    str13 = str9;
                                    jJ1 = yblVarL0.J0(str13.getBytes(StandardCharsets.UTF_8));
                                }
                                n0l n0lVar17 = f0lVarG2.a.y;
                                f4l.m(n0lVar17);
                                n0lVar17.P();
                                str18 = str12;
                                if (jJ1 != f0lVarG2.w) {
                                    i7lVarZ.c();
                                    ((k7l) i7lVarZ.t).e1();
                                }
                            } else {
                                str18 = str12;
                                str13 = str9;
                            }
                        } else {
                            str18 = str12;
                            str13 = str9;
                        }
                        i2++;
                        str9 = str13;
                    }
                    wzkVarI2 = sblVar.i0();
                    k7l k7lVar6 = (k7l) i7lVarZ.e();
                    wzkVarI2.P();
                    wzkVarI2.b0();
                    ual.m(k7lVar6.t());
                    byte[] bArrA11 = k7lVar6.a();
                    jJ0 = wzkVarI2.t.l0().J0(bArrA11);
                    ContentValues contentValues7 = new ContentValues();
                    contentValues7.put("app_id", k7lVar6.t());
                    contentValues7.put("metadata_fingerprint", Long.valueOf(jJ0));
                    contentValues7.put("metadata", bArrA11);
                    wzkVarI2.S0().insertWithOnConflict("raw_events_metadata", null, contentValues7, 4);
                    wzkVarI3 = sblVar.i0();
                    rskVar3 = rskVar2;
                    it2 = rskVar3.g.q.keySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            c4l c4lVarH6 = sblVar.h0();
                            str10 = rskVar3.a;
                            zO0 = c4lVarH6.o0(str10, rskVar3.b);
                            szkVarG1 = sblVar.i0().g0(sblVar.b(), str10, 1L, false, false, false, false, false, false);
                            if (zO0) {
                                j8 = jJ0;
                                break;
                            } else {
                                j8 = jJ0;
                                if (szkVarG1.e < sblVar.g0().h0(str10, z0l.p)) {
                                    break;
                                }
                            }
                        } else if ("_r".equals(it2.next())) {
                            j8 = jJ0;
                        }
                        i = 1;
                        break;
                    }
                    wzkVarI3.P();
                    wzkVarI3.b0();
                    str11 = rskVar3.a;
                    ual.m(str11);
                    byte[] bArrA12 = wzkVarI3.t.l0().z0(rskVar3).a();
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str11);
                    contentValues.put("name", rskVar3.b);
                    contentValues.put("timestamp", Long.valueOf(rskVar3.d));
                    contentValues.put("metadata_fingerprint", Long.valueOf(j8));
                    contentValues.put("data", bArrA12);
                    contentValues.put("realtime", Integer.valueOf(i));
                    contentValues.put("elapsed_time", Long.valueOf(rskVar3.e));
                    if (wzkVarI3.S0().insert("raw_events", null, contentValues) == -1) {
                        ((f4l) wzkVarI3.q).d().x.b("Failed to insert raw event (got -1). appId", k2l.d0(str11));
                    } else {
                        sblVar.H = 0L;
                    }
                    sblVar.i0().Q0();
                    sblVar.i0().R0();
                    sblVar.O();
                    sblVar.d().F.b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                    return;
                    sblVar.i0().R0();
                    throw th;
                }
                if (jIntValue % 1000 == 1) {
                    d().x.c(k2l.d0(str4), Long.valueOf(j3), "Data loss. Too many events logged. appId, count");
                }
                if (zJ0) {
                    i0().K0(1L, 0L, str4, "event_dropped_count", "quota_exceeded");
                }
                i0().Q0();
            }
            i0().R0();
        } catch (Throwable th3) {
            th = th3;
            sblVar = this;
        }
    }

    public final ybl l0() {
        ybl yblVar = this.y;
        W(yblVar);
        return yblVar;
    }

    public final void m(f0l f0lVar, i7l i7lVar) throws Throwable {
        vmb vmbVar;
        e8l e8lVar;
        fzk fzkVar;
        g().P();
        n0();
        String strG0 = ((k7l) i7lVar.t).G0();
        EnumMap enumMap = new EnumMap(kzk.class);
        int length = strG0.length();
        int length2 = kzk.values().length;
        fzk fzkVar2 = fzk.UNSET;
        int i = 0;
        if (length < length2 || strG0.charAt(0) != '1') {
            vmbVar = new vmb((byte) 18);
        } else {
            kzk[] kzkVarArrValues = kzk.values();
            int length3 = kzkVarArrValues.length;
            int i2 = 0;
            int i3 = 1;
            while (i2 < length3) {
                kzk kzkVar = kzkVarArrValues[i2];
                int i4 = i3 + 1;
                char cCharAt = strG0.charAt(i3);
                fzk[] fzkVarArrValues = fzk.values();
                int length4 = fzkVarArrValues.length;
                int i5 = i;
                while (true) {
                    if (i5 >= length4) {
                        fzkVar = fzkVar2;
                        break;
                    }
                    fzkVar = fzkVarArrValues[i5];
                    if (fzkVar.q == cCharAt) {
                        break;
                    } else {
                        i5++;
                    }
                }
                enumMap.put(kzkVar, fzkVar);
                i2++;
                i3 = i4;
                i = 0;
            }
            vmbVar = new vmb(enumMap);
        }
        String strH = f0lVar.H();
        g().P();
        n0();
        lzk lzkVarA = a(strH);
        EnumMap enumMap2 = lzkVarA.a;
        kzk kzkVar2 = kzk.t;
        izk izkVar = (izk) enumMap2.get(kzkVar2);
        izk izkVar2 = izk.t;
        if (izkVar == null) {
            izkVar = izkVar2;
        }
        int i6 = lzkVarA.b;
        int iOrdinal = izkVar.ordinal();
        fzk fzkVar3 = fzk.REMOTE_ENFORCED_DEFAULT;
        fzk fzkVar4 = fzk.FAILSAFE;
        if (iOrdinal == 1) {
            vmbVar.t(kzkVar2, fzkVar3);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            vmbVar.s(kzkVar2, i6);
        } else {
            vmbVar.t(kzkVar2, fzkVar4);
        }
        kzk kzkVar3 = kzk.u;
        izk izkVar3 = (izk) enumMap2.get(kzkVar3);
        if (izkVar3 != null) {
            izkVar2 = izkVar3;
        }
        int iOrdinal2 = izkVar2.ordinal();
        if (iOrdinal2 == 1) {
            vmbVar.t(kzkVar3, fzkVar3);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            vmbVar.s(kzkVar3, i6);
        } else {
            vmbVar.t(kzkVar3, fzkVar4);
        }
        String strH2 = f0lVar.H();
        g().P();
        n0();
        hzk hzkVarS0 = s0(strH2, q0(strH2), a(strH2), vmbVar);
        String str = hzkVarS0.d;
        Boolean bool = hzkVarS0.c;
        ual.p(bool);
        boolean zBooleanValue = bool.booleanValue();
        i7lVar.c();
        ((k7l) i7lVar.t).j1(zBooleanValue);
        if (!TextUtils.isEmpty(str)) {
            i7lVar.c();
            ((k7l) i7lVar.t).k1(str);
        }
        g().P();
        n0();
        Iterator it = Collections.unmodifiableList(((k7l) i7lVar.t).W1()).iterator();
        do {
            if (!it.hasNext()) {
                e8lVar = null;
                break;
            }
            e8lVar = (e8l) it.next();
        } while (!"_npa".equals(e8lVar.v()));
        if (e8lVar != null) {
            EnumMap enumMap3 = (EnumMap) vmbVar.t;
            kzk kzkVar4 = kzk.w;
            fzk fzkVar5 = (fzk) enumMap3.get(kzkVar4);
            if (fzkVar5 == null) {
                fzkVar5 = fzkVar2;
            }
            if (fzkVar5 == fzkVar2) {
                wzk wzkVar = this.u;
                W(wzkVar);
                ccl cclVarY0 = wzkVar.Y0(f0lVar.H(), "_npa");
                fzk fzkVar6 = fzk.MANIFEST;
                fzk fzkVar7 = fzk.API;
                if (cclVarY0 != null) {
                    String str2 = cclVarY0.b;
                    if ("tcf".equals(str2)) {
                        vmbVar.t(kzkVar4, fzk.TCF);
                    } else if ("app".equals(str2)) {
                        vmbVar.t(kzkVar4, fzkVar7);
                    } else {
                        vmbVar.t(kzkVar4, fzkVar6);
                    }
                } else {
                    Boolean boolA = f0lVar.A();
                    if (boolA == null || ((boolA.booleanValue() && e8lVar.z() != 1) || !(boolA.booleanValue() || e8lVar.z() == 0))) {
                        vmbVar.t(kzkVar4, fzkVar7);
                    } else {
                        vmbVar.t(kzkVar4, fzkVar6);
                    }
                }
            }
        } else {
            int iE = E(f0lVar.H(), vmbVar);
            c8l c8lVarC = e8l.C();
            c8lVarC.c();
            ((e8l) c8lVarC.t).E("_npa");
            e().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c8lVarC.c();
            ((e8l) c8lVarC.t).D(jCurrentTimeMillis);
            c8lVarC.c();
            ((e8l) c8lVarC.t).H(iE);
            e8l e8lVar2 = (e8l) c8lVarC.e();
            i7lVar.c();
            ((k7l) i7lVar.t).i0(e8lVar2);
            d().F.c("non_personalized_ads(_npa)", Integer.valueOf(iE), "Setting user property");
        }
        String string = vmbVar.toString();
        i7lVar.c();
        ((k7l) i7lVar.t).i1(string);
        String strH3 = f0lVar.H();
        c4l c4lVar = this.q;
        c4lVar.P();
        c4lVar.f0(strH3);
        i4l i4lVarQ0 = c4lVar.q0(strH3);
        boolean z = i4lVarQ0 == null || !i4lVarQ0.w() || i4lVarQ0.x();
        List listL = i7lVar.L();
        for (int i7 = 0; i7 < listL.size(); i7++) {
            if ("_tcf".equals(((n6l) listL.get(i7)).y())) {
                k6l k6lVar = (k6l) ((n6l) listL.get(i7)).k();
                List listH = k6lVar.h();
                for (int i8 = 0; i8 < listH.size(); i8++) {
                    if ("_tcfd".equals(((v6l) listH.get(i8)).u())) {
                        String strW = ((v6l) listH.get(i8)).w();
                        if (z && strW.length() > 4) {
                            char[] charArray = strW.toCharArray();
                            int i9 = 1;
                            while (true) {
                                if (i9 >= 64) {
                                    i9 = 0;
                                    break;
                                } else if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9)) {
                                    break;
                                } else {
                                    i9++;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9 | 1);
                            strW = String.valueOf(charArray);
                        }
                        t6l t6lVarF = v6l.F();
                        t6lVarF.h("_tcfd");
                        t6lVarF.i(strW);
                        k6lVar.c();
                        ((n6l) k6lVar.t).K(i8, (v6l) t6lVarF.e());
                        break;
                    }
                }
                i7lVar.P(i7, k6lVar);
                return;
            }
        }
    }

    public final gcl m0() {
        f4l f4lVar = this.E;
        ual.p(f4lVar);
        gcl gclVar = f4lVar.A;
        f4l.k(gclVar);
        return gclVar;
    }

    public final void n(f0l f0lVar, i7l i7lVar) {
        Serializable serializableT0;
        g().P();
        n0();
        k5l k5lVarY = m5l.Y();
        f4l f4lVar = f0lVar.a;
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.P();
        byte[] bArr = f0lVar.H;
        if (bArr != null) {
            try {
                k5lVarY = (k5l) ybl.L0(k5lVarY, bArr);
            } catch (vok unused) {
                d().A.b("Failed to parse locally stored ad campaign info. appId", k2l.d0(f0lVar.H()));
            }
        }
        Iterator it = i7lVar.L().iterator();
        while (it.hasNext()) {
            n6l n6lVar = (n6l) it.next();
            if (n6lVar.y().equals("_cmp")) {
                v6l v6lVarN0 = ybl.n0("gclid", n6lVar);
                Serializable serializableT1 = v6lVarN0 == null ? null : ybl.t0(v6lVarN0);
                if (serializableT1 == null) {
                    serializableT1 = "";
                }
                String str = (String) serializableT1;
                v6l v6lVarN1 = ybl.n0("gbraid", n6lVar);
                Serializable serializableT2 = v6lVarN1 == null ? null : ybl.t0(v6lVarN1);
                if (serializableT2 == null) {
                    serializableT2 = "";
                }
                String str2 = (String) serializableT2;
                v6l v6lVarN2 = ybl.n0("gad_source", n6lVar);
                Serializable serializableT3 = v6lVarN2 == null ? null : ybl.t0(v6lVarN2);
                if (serializableT3 == null) {
                    serializableT3 = "";
                }
                String str3 = (String) serializableT3;
                v6l v6lVarN3 = ybl.n0("deep_link_url", n6lVar);
                Serializable serializableT4 = v6lVarN3 == null ? null : ybl.t0(v6lVarN3);
                String str4 = (String) (serializableT4 != null ? serializableT4 : "");
                String[] strArrSplit = ((String) z0l.P0.a(null)).split(",");
                l0();
                HashMap map = new HashMap();
                for (v6l v6lVar : n6lVar.v()) {
                    Iterator it2 = it;
                    if (Arrays.asList(strArrSplit).contains(v6lVar.u()) && (serializableT0 = ybl.t0(v6lVar)) != null) {
                        map.put(v6lVar.u(), serializableT0);
                    }
                    it = it2;
                }
                Iterator it3 = it;
                if (!map.isEmpty()) {
                    v6l v6lVarN4 = ybl.n0("click_timestamp", n6lVar);
                    Serializable serializableT5 = v6lVarN4 == null ? null : ybl.t0(v6lVarN4);
                    long jLongValue = ((Long) (serializableT5 != null ? serializableT5 : 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = n6lVar.A();
                    }
                    long j = jLongValue;
                    v6l v6lVarN5 = ybl.n0("_cis", n6lVar);
                    if ("referrer API v2".equals(v6lVarN5 == null ? null : ybl.t0(v6lVarN5))) {
                        if (j > ((m5l) k5lVarY.t).V()) {
                            if (str.isEmpty()) {
                                k5lVarY.c();
                                ((m5l) k5lVarY.t).w();
                            } else {
                                k5lVarY.c();
                                ((m5l) k5lVarY.t).v(str);
                            }
                            if (str2.isEmpty()) {
                                k5lVarY.c();
                                ((m5l) k5lVarY.t).y();
                            } else {
                                k5lVarY.c();
                                ((m5l) k5lVarY.t).x(str2);
                            }
                            if (str3.isEmpty()) {
                                k5lVarY.c();
                                ((m5l) k5lVarY.t).A();
                            } else {
                                k5lVarY.c();
                                ((m5l) k5lVarY.t).z(str3);
                            }
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).B(j);
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).D().clear();
                            HashMap mapF = F(n6lVar);
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).D().putAll(mapF);
                        }
                    } else if (j > ((m5l) k5lVarY.t).N()) {
                        if (str.isEmpty()) {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).b0();
                        } else {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).a0(str);
                        }
                        if (str2.isEmpty()) {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).d0();
                        } else {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).c0(str2);
                        }
                        if (str3.isEmpty()) {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).t();
                        } else {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).e0(str3);
                        }
                        if (str4.isEmpty()) {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).F();
                        } else {
                            k5lVarY.c();
                            ((m5l) k5lVarY.t).E(str4);
                        }
                        k5lVarY.c();
                        ((m5l) k5lVarY.t).u(j);
                        k5lVarY.c();
                        ((m5l) k5lVarY.t).C().clear();
                        HashMap mapF2 = F(n6lVar);
                        k5lVarY.c();
                        ((m5l) k5lVarY.t).C().putAll(mapF2);
                    }
                }
                it = it3;
            }
        }
        if (!((m5l) k5lVarY.e()).equals(m5l.Z())) {
            m5l m5lVar = (m5l) k5lVarY.e();
            i7lVar.c();
            ((k7l) i7lVar.t).m1(m5lVar);
        }
        byte[] bArrA = ((m5l) k5lVarY.e()).a();
        n0l n0lVar2 = f4lVar.y;
        f4l.m(n0lVar2);
        n0lVar2.P();
        f0lVar.U |= f0lVar.H != bArrA;
        f0lVar.H = bArrA;
        if (f0lVar.o()) {
            wzk wzkVar = this.u;
            W(wzkVar);
            wzkVar.f0(f0lVar, false);
        }
        for (int i = 0; i < i7lVar.M(); i++) {
            n6l n6lVarN = i7lVar.N(i);
            if ("_cmp".equals(n6lVarN.y())) {
                k6l k6lVar = (k6l) n6lVarN.k();
                List listH = k6lVar.h();
                for (int i2 = 0; i2 < listH.size(); i2++) {
                    if ("deep_link_url".equals(((v6l) listH.get(i2)).u())) {
                        k6lVar.m(i2);
                        i7lVar.P(i, k6lVar);
                        break;
                    }
                }
            }
        }
        if (g0().j0(null, z0l.O0)) {
            wzk wzkVar2 = this.u;
            W(wzkVar2);
            wzkVar2.W0(f0lVar.H(), "_lgclid");
        }
    }

    public final void n0() {
        if (this.F.get()) {
            return;
        }
        ds.r("UploadController is not initialized");
    }

    public final void o(String str, i7l i7lVar) {
        g().P();
        n0();
        c4l c4lVar = this.q;
        W(c4lVar);
        c4lVar.P();
        c4lVar.f0(str);
        List list = (List) c4lVar.z.get(str);
        if (list != null) {
            i7lVar.c();
            ((k7l) i7lVar.t).Z0(list);
        }
    }

    public final void o0(vel velVar) throws Throwable {
        g().P();
        n0();
        String str = velVar.q;
        ual.m(str);
        lzk lzkVarC = lzk.c(velVar.P, velVar.K);
        a(str);
        d().F.c(str, lzkVarC, "Setting storage consent for package");
        g().P();
        n0();
        this.U.put(str, lzkVarC);
        wzk wzkVar = this.u;
        W(wzkVar);
        wzkVar.J0(str, lzkVarC);
    }

    public final String p(lzk lzkVar) {
        if (!lzkVar.i(kzk.u)) {
            return null;
        }
        byte[] bArr = new byte[16];
        m0().d1().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final void p0(vel velVar) throws Throwable {
        g().P();
        n0();
        String str = velVar.q;
        ual.m(str);
        hzk hzkVarB = hzk.b(velVar.Q);
        d().F.c(str, hzkVarB, "Setting DMA consent for package");
        g().P();
        n0();
        izk izkVarA = hzk.c(100, r0(str)).a();
        this.V.put(str, hzkVarB);
        wzk wzkVar = this.u;
        W(wzkVar);
        ual.p(str);
        ual.p(hzkVarB);
        wzkVar.P();
        wzkVar.b0();
        lzk lzkVarI0 = wzkVar.I0(str);
        lzk lzkVar = lzk.c;
        if (lzkVarI0 == lzkVar) {
            wzkVar.J0(str, lzkVar);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", hzkVarB.b);
        wzkVar.x0(contentValues);
        izk izkVarA2 = hzk.c(100, r0(str)).a();
        g().P();
        n0();
        izk izkVar = izk.w;
        izk izkVar2 = izk.v;
        boolean z = izkVarA == izkVar2 && izkVarA2 == izkVar;
        boolean z2 = izkVarA == izkVar && izkVarA2 == izkVar2;
        if (z || z2) {
            d().F.b("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            wzk wzkVar2 = this.u;
            W(wzkVar2);
            if (wzkVar2.g0(b(), str, 1L, false, false, false, false, false, false).f < g0().h0(str, z0l.u0)) {
                bundle.putLong("_r", 1L);
                wzk wzkVar3 = this.u;
                W(wzkVar3);
                d().F.c(str, Long.valueOf(wzkVar3.g0(b(), str, 1L, false, false, false, false, false, true).f), "_dcu realtime event count");
            }
            this.c0.c(str, "_dcu", bundle);
        }
    }

    public final void q(ArrayList arrayList) {
        ual.k(!arrayList.isEmpty());
        if (this.R != null) {
            d().x.a("Set uploading progress before finishing the previous upload");
        } else {
            this.R = new ArrayList(arrayList);
        }
    }

    public final hzk q0(String str) {
        g().P();
        n0();
        HashMap map = this.V;
        hzk hzkVar = (hzk) map.get(str);
        if (hzkVar != null) {
            return hzkVar;
        }
        wzk wzkVar = this.u;
        W(wzkVar);
        ual.p(str);
        wzkVar.P();
        wzkVar.b0();
        hzk hzkVarB = hzk.b(wzkVar.w0("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        map.put(str, hzkVarB);
        return hzkVarB;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x019f A[Catch: all -> 0x01bb, TryCatch #3 {all -> 0x01bb, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0028, B:8:0x002e, B:9:0x003b, B:11:0x0043, B:12:0x0048, B:16:0x0056, B:17:0x0063, B:19:0x006e, B:20:0x007e, B:22:0x00a8, B:24:0x00ae, B:25:0x00b1, B:27:0x00c7, B:28:0x00dc, B:30:0x00ed, B:32:0x00f3, B:40:0x0120, B:41:0x0123, B:44:0x0129, B:45:0x012c, B:46:0x012d, B:47:0x0132, B:62:0x0196, B:63:0x0199, B:65:0x019f, B:67:0x01aa, B:73:0x01b7, B:74:0x01ba, B:33:0x00f8, B:35:0x0108, B:38:0x010e), top: B:82:0x000e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa A[Catch: all -> 0x01bb, TRY_LEAVE, TryCatch #3 {all -> 0x01bb, blocks: (B:3:0x000e, B:5:0x001b, B:6:0x0028, B:8:0x002e, B:9:0x003b, B:11:0x0043, B:12:0x0048, B:16:0x0056, B:17:0x0063, B:19:0x006e, B:20:0x007e, B:22:0x00a8, B:24:0x00ae, B:25:0x00b1, B:27:0x00c7, B:28:0x00dc, B:30:0x00ed, B:32:0x00f3, B:40:0x0120, B:41:0x0123, B:44:0x0129, B:45:0x012c, B:46:0x012d, B:47:0x0132, B:62:0x0196, B:63:0x0199, B:65:0x019f, B:67:0x01aa, B:73:0x01b7, B:74:0x01ba, B:33:0x00f8, B:35:0x0108, B:38:0x010e), top: B:82:0x000e, inners: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [sbl] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v17, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v8, types: [long] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r() {
        SQLiteException e;
        f0l f0lVarG1;
        g().P();
        n0();
        this.O = true;
        try {
            f4l f4lVar = this.E;
            f4lVar.getClass();
            Boolean bool = f4lVar.o().w;
            if (bool == null) {
                d().A.a("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                d().x.a("Upload called in the client side when service should be used");
            } else if (this.H > 0) {
                O();
            } else {
                g().P();
                if (this.R != null) {
                    d().F.a("Uploading requested multiple times");
                } else {
                    u2l u2lVar = this.t;
                    W(u2lVar);
                    if (u2lVar.e0()) {
                        e().getClass();
                        ?? CurrentTimeMillis = System.currentTimeMillis();
                        ?? r7 = 0;
                        cursorRawQuery = null;
                        Cursor cursorRawQuery = null;
                        string = null;
                        string = null;
                        String string = null;
                        int iH0 = g0().h0(null, z0l.r0);
                        g0();
                        long jLongValue = CurrentTimeMillis - ((Long) z0l.e.a(null)).longValue();
                        for (int i = 0; i < iH0 && H(null, jLongValue); i++) {
                        }
                        g().P();
                        G();
                        long jA = this.A.z.a();
                        if (jA != 0) {
                            d().E.b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(CurrentTimeMillis - jA)));
                        }
                        wzk wzkVar = this.u;
                        W(wzkVar);
                        String strM0 = wzkVar.m0();
                        long j = -1;
                        if (TextUtils.isEmpty(strM0)) {
                            try {
                                this.T = -1L;
                                wzk wzkVar2 = this.u;
                                W(wzkVar2);
                                g0();
                                long jLongValue2 = CurrentTimeMillis - ((Long) z0l.e.a(null)).longValue();
                                wzkVar2.P();
                                wzkVar2.b0();
                                try {
                                    CurrentTimeMillis = wzkVar2.S0().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jLongValue2)});
                                    try {
                                        if (CurrentTimeMillis.moveToFirst()) {
                                            string = CurrentTimeMillis.getString(0);
                                        } else {
                                            k2l k2lVar = ((f4l) wzkVar2.q).x;
                                            f4l.m(k2lVar);
                                            k2lVar.F.a("No expired configs for apps with pending events");
                                        }
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        k2l k2lVar2 = ((f4l) wzkVar2.q).x;
                                        f4l.m(k2lVar2);
                                        k2lVar2.x.b("Error selecting expired configs", e);
                                        if (CurrentTimeMillis != 0) {
                                        }
                                        if (!TextUtils.isEmpty(string)) {
                                            wzk wzkVar3 = this.u;
                                            W(wzkVar3);
                                            f0lVarG1 = wzkVar3.g1(string);
                                            if (f0lVarG1 != null) {
                                                z(f0lVarG1);
                                            }
                                        }
                                        this.O = false;
                                        P();
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    CurrentTimeMillis = 0;
                                } catch (Throwable th) {
                                    th = th;
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                    throw th;
                                }
                                CurrentTimeMillis.close();
                                if (!TextUtils.isEmpty(string)) {
                                    wzk wzkVar4 = this.u;
                                    W(wzkVar4);
                                    f0lVarG1 = wzkVar4.g1(string);
                                    if (f0lVarG1 != null) {
                                        z(f0lVarG1);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r7 = CurrentTimeMillis;
                            }
                        } else {
                            if (this.T == -1) {
                                wzk wzkVar5 = this.u;
                                W(wzkVar5);
                                try {
                                    try {
                                        cursorRawQuery = wzkVar5.S0().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(0);
                                        }
                                    } catch (Throwable th3) {
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        throw th3;
                                    }
                                } catch (SQLiteException e4) {
                                    k2l k2lVar3 = ((f4l) wzkVar5.q).x;
                                    f4l.m(k2lVar3);
                                    k2lVar3.x.b("Error querying raw events", e4);
                                    if (cursorRawQuery != null) {
                                    }
                                    this.T = j;
                                    s(strM0, CurrentTimeMillis);
                                    this.O = false;
                                    P();
                                }
                                cursorRawQuery.close();
                                this.T = j;
                            }
                            s(strM0, CurrentTimeMillis);
                        }
                    } else {
                        d().F.a("Network not connected, ignoring upload request");
                        O();
                    }
                }
            }
            this.O = false;
            P();
        } catch (Throwable th4) {
            this.O = false;
            P();
            throw th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    public final Bundle r0(String str) throws Throwable {
        g().P();
        n0();
        c4l c4lVar = this.q;
        W(c4lVar);
        if (c4lVar.q0(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        lzk lzkVarA = a(str);
        Bundle bundle2 = new Bundle();
        Iterator it = lzkVarA.a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iOrdinal = ((izk) entry.getValue()).ordinal();
            String str2 = iOrdinal != 2 ? iOrdinal != 3 ? null : "granted" : "denied";
            if (str2 != null) {
                bundle2.putString(((kzk) entry.getKey()).q, str2);
            }
        }
        bundle.putAll(bundle2);
        hzk hzkVarS0 = s0(str, q0(str), lzkVarA, new vmb((byte) 18));
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : hzkVarS0.e.entrySet()) {
            int iOrdinal2 = ((izk) entry2.getValue()).ordinal();
            String str3 = iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : "granted" : "denied";
            if (str3 != null) {
                bundle3.putString(((kzk) entry2.getKey()).q, str3);
            }
        }
        Boolean bool = hzkVarS0.c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = hzkVarS0.d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        wzk wzkVar = this.u;
        W(wzkVar);
        ccl cclVarY0 = wzkVar.Y0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (cclVarY0 != null ? cclVarY0.e.equals(1L) : E(str, new vmb((byte) 18))) ? "granted" : "denied");
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0236  */
    /* JADX WARN: Code duplicated, block: B:108:0x0242  */
    /* JADX WARN: Code duplicated, block: B:110:0x024e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0259  */
    /* JADX WARN: Code duplicated, block: B:116:0x0271  */
    /* JADX WARN: Code duplicated, block: B:119:0x027b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0297  */
    /* JADX WARN: Code duplicated, block: B:127:0x029e  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:142:0x0338  */
    /* JADX WARN: Code duplicated, block: B:144:0x0387  */
    /* JADX WARN: Code duplicated, block: B:146:0x0395  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:154:0x03df  */
    /* JADX WARN: Code duplicated, block: B:155:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:200:0x0544  */
    /* JADX WARN: Code duplicated, block: B:202:0x057c  */
    /* JADX WARN: Code duplicated, block: B:209:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:211:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:216:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:219:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:223:0x0608  */
    /* JADX WARN: Code duplicated, block: B:227:0x061f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0633  */
    /* JADX WARN: Code duplicated, block: B:234:0x0643  */
    /* JADX WARN: Code duplicated, block: B:236:0x0659  */
    /* JADX WARN: Code duplicated, block: B:239:0x0667  */
    /* JADX WARN: Code duplicated, block: B:241:0x0673  */
    /* JADX WARN: Code duplicated, block: B:244:0x0692  */
    /* JADX WARN: Code duplicated, block: B:249:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:251:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:253:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:254:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:257:0x06f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:260:0x06fc A[PHI: r3
      0x06fc: PHI (r3v3 boolean) = (r3v2 boolean), (r3v16 boolean) binds: [B:256:0x06f2, B:258:0x06f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:263:0x0710  */
    /* JADX WARN: Code duplicated, block: B:269:0x0740  */
    /* JADX WARN: Code duplicated, block: B:270:0x074d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0766  */
    /* JADX WARN: Code duplicated, block: B:277:0x0783 A[LOOP:6: B:275:0x077d->B:277:0x0783, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:280:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:281:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:284:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:287:0x081a A[LOOP:7: B:285:0x0814->B:287:0x081a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:290:0x086f  */
    /* JADX WARN: Code duplicated, block: B:292:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:293:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:295:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:297:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:298:0x08db  */
    /* JADX WARN: Code duplicated, block: B:302:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:305:0x08f8 A[LOOP:8: B:303:0x08f2->B:305:0x08f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x094e  */
    /* JADX WARN: Code duplicated, block: B:310:0x096c  */
    /* JADX WARN: Code duplicated, block: B:312:0x0978  */
    /* JADX WARN: Code duplicated, block: B:315:0x0988 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:316:0x0989  */
    /* JADX WARN: Code duplicated, block: B:318:0x0998  */
    /* JADX WARN: Code duplicated, block: B:319:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:328:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:337:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:357:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x028f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[LOOP:0: B:117:0x0275->B:359:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x06be A[EDGE_INSN: B:364:0x06be->B:247:0x06be BREAK  A[LOOP:2: B:140:0x032c->B:246:0x06ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x06ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x063e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x0614 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0600 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x09e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x09d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0725 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x071c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:? A[LOOP:5: B:261:0x070a->B:381:?, LOOP_END, SYNTHETIC] */
    public final void s(String str, long j) throws Throwable {
        Cursor cursor;
        Cursor cursor2;
        List listSubList;
        lzk lzkVarA;
        kzk kzkVar;
        e7l e7lVarA;
        int size;
        ArrayList arrayList;
        boolean z;
        boolean zI;
        kzk kzkVar2;
        boolean zI2;
        boolean zJ0;
        ebl eblVar;
        dbl dblVarB0;
        String str2;
        g2l g2lVar;
        boolean z2;
        int i;
        c4l c4lVar;
        boolean z3;
        ybl yblVar;
        String str3;
        f4l f4lVar;
        ArrayList arrayList2;
        g7l g7lVar;
        ArrayList arrayList3;
        boolean z4;
        g2l g2lVar2;
        Iterator it;
        String string;
        e7l e7lVarB;
        String str4;
        ArrayList arrayList4;
        Iterator it2;
        e7l e7lVar;
        String strX;
        g7l g7lVar2;
        e7l e7lVar2;
        int i2;
        e7l e7lVarA2;
        String str5;
        boolean zIsEmpty;
        g2l g2lVar3;
        g2l g2lVar4;
        dbl dblVar;
        g2l g2lVar5;
        g2l g2lVar6;
        u2l u2lVar;
        String strB0;
        int i3;
        int iU1;
        i7l i7lVar;
        ve0 ve0Var;
        Set set;
        String strZ;
        ArrayList arrayList5;
        Iterator it3;
        boolean z5;
        boolean z6;
        Long lValueOf;
        Long lValueOf2;
        n6l n6lVar;
        v6l v6lVarN0;
        v6l v6lVarN1;
        b8l b8lVar;
        lbl lblVar;
        int iM0;
        String strK2;
        int iIndexOf;
        Iterator it4;
        String strZ2;
        int i4;
        k7l k7lVar;
        k7l k7lVar2;
        wzk wzkVar;
        long jZ;
        k7l k7lVar3;
        long jZ2;
        long j2;
        String str6 = str;
        int iH0 = g0().h0(str6, z0l.h);
        int i5 = 0;
        int iMax = Math.max(0, g0().h0(str6, z0l.i));
        wzk wzkVar2 = this.u;
        W(wzkVar2);
        f4l f4lVar2 = (f4l) wzkVar2.q;
        wzkVar2.P();
        wzkVar2.b0();
        int i6 = 1;
        ual.k(iH0 > 0);
        ual.k(iMax > 0);
        ual.m(str6);
        try {
            Cursor cursorQuery = wzkVar2.S0().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str6}, null, null, "rowid", String.valueOf(iH0));
            try {
                if (cursorQuery.moveToFirst()) {
                    ArrayList arrayList6 = new ArrayList();
                    int length = 0;
                    while (true) {
                        long j3 = cursorQuery.getLong(i5);
                        try {
                            byte[] blob = cursorQuery.getBlob(i6);
                            ybl yblVar2 = wzkVar2.t.y;
                            W(yblVar2);
                            try {
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                wzkVar = wzkVar2;
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i7 = gZIPInputStream.read(bArr);
                                        if (i7 <= 0) {
                                            break;
                                        }
                                        cursor2 = cursorQuery;
                                        try {
                                            byteArrayOutputStream.write(bArr, 0, i7);
                                            cursorQuery = cursor2;
                                        } catch (IOException e) {
                                            e = e;
                                        }
                                        try {
                                            k2l k2lVar = ((f4l) yblVar2.q).x;
                                            f4l.m(k2lVar);
                                            k2lVar.x.b("Failed to ungzip content", e);
                                            throw e;
                                        } catch (IOException e2) {
                                            e = e2;
                                            k2l k2lVar2 = f4lVar2.x;
                                            f4l.m(k2lVar2);
                                            k2lVar2.x.c(k2l.d0(str6), e, "Failed to unzip queued bundle. appId");
                                            try {
                                                try {
                                                    if (cursor2.moveToNext()) {
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                    cursor2.close();
                                                    listSubList = arrayList6;
                                                } catch (SQLiteException e3) {
                                                    e = e3;
                                                    k2l k2lVar3 = f4lVar2.x;
                                                    f4l.m(k2lVar3);
                                                    k2lVar3.x.c(k2l.d0(str6), e, "Error querying bundles. appId");
                                                    listSubList = Collections.EMPTY_LIST;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                }
                                                if (listSubList.isEmpty()) {
                                                    d().F.b("No bundles to upload. appId", str6);
                                                    return;
                                                }
                                                if (g0().j0(str6, z0l.M)) {
                                                    g().P();
                                                    if (this.R != null) {
                                                        d().F.a("Uploading requested multiple times");
                                                        return;
                                                    }
                                                }
                                                lzkVarA = a(str);
                                                kzkVar = kzk.t;
                                                if (lzkVarA.i(kzkVar)) {
                                                    it4 = listSubList.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            strZ2 = null;
                                                            break;
                                                        }
                                                        k7lVar2 = (k7l) ((Pair) it4.next()).first;
                                                        if (!k7lVar2.z().isEmpty()) {
                                                            strZ2 = k7lVar2.z();
                                                            break;
                                                        }
                                                    }
                                                    if (strZ2 != null) {
                                                        while (i4 < listSubList.size()) {
                                                            k7lVar = (k7l) ((Pair) listSubList.get(i4)).first;
                                                            if (k7lVar.z().isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                }
                                                e7lVarA = g7l.A();
                                                size = listSubList.size();
                                                arrayList = new ArrayList(listSubList.size());
                                                if ("1".equals(g0().v.b(str6, "gaia_collection_enabled"))) {
                                                    z = false;
                                                } else {
                                                    z = false;
                                                }
                                                zI = a(str).i(kzkVar);
                                                lzk lzkVarA2 = a(str);
                                                kzkVar2 = kzk.u;
                                                zI2 = lzkVarA2.i(kzkVar2);
                                                zJ0 = g0().j0(str6, z0l.L0);
                                                eblVar = this.B;
                                                dblVarB0 = eblVar.b0(str6);
                                                str2 = dblVarB0.a;
                                                g2lVar = dblVarB0.c;
                                                z2 = z;
                                                i = 0;
                                                while (true) {
                                                    c4lVar = this.q;
                                                    z3 = zJ0;
                                                    yblVar = this.y;
                                                    str3 = str2;
                                                    f4lVar = this.E;
                                                    if (i < size) {
                                                        break;
                                                    }
                                                    int i8 = size;
                                                    i7lVar = (i7l) ((k7l) ((Pair) listSubList.get(i)).first).k();
                                                    List list = listSubList;
                                                    arrayList.add((Long) ((Pair) listSubList.get(i)).second);
                                                    g0().f0();
                                                    i7lVar.c();
                                                    ((k7l) i7lVar.t).A1();
                                                    i7lVar.c();
                                                    ((k7l) i7lVar.t).k0(j);
                                                    f4lVar.getClass();
                                                    i7lVar.c();
                                                    ((k7l) i7lVar.t).M1();
                                                    if (!z2) {
                                                        if (!((k7l) i7lVar.t).S().isEmpty()) {
                                                            d().F.b("dsid is cleared since it's not enabled to upload", str6);
                                                        }
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).X0();
                                                    }
                                                    if (!zI) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).C1();
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).E1();
                                                    }
                                                    if (!zI2) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).G1();
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    ve0Var = c4lVar.w;
                                                    set = (Set) ve0Var.get(str6);
                                                    if (set != null) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).f1(set);
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    if (ve0Var.get(str6) != null) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).t1();
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    if (ve0Var.get(str6) != null) {
                                                        strK2 = ((k7l) i7lVar.t).k2();
                                                        if (!TextUtils.isEmpty(strK2)) {
                                                            String strSubstring = strK2.substring(0, iIndexOf);
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).r1(strSubstring);
                                                        }
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    if (ve0Var.get(str6) != null) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).j0(iM0);
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    if (ve0Var.get(str6) != null) {
                                                        if (!((k7l) i7lVar.t).S().isEmpty()) {
                                                            d().F.b("dsid is cleared due to data control", str6);
                                                        }
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).X0();
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    if (ve0Var.get(str6) == null) {
                                                        kzkVar2 = kzkVar2;
                                                    } else {
                                                        kzkVar2 = kzkVar2;
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    if (ve0Var.get(str6) != null) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).e1();
                                                    }
                                                    if (!z3) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).e1();
                                                    }
                                                    if (!zI2) {
                                                        i7lVar.c();
                                                        ((k7l) i7lVar.t).O1();
                                                    }
                                                    strZ = ((k7l) i7lVar.t).z();
                                                    if (TextUtils.isEmpty(strZ)) {
                                                        arrayList5 = new ArrayList(i7lVar.L());
                                                        it3 = arrayList5.iterator();
                                                        z5 = false;
                                                        z6 = false;
                                                        lValueOf = null;
                                                        lValueOf2 = null;
                                                        while (it3.hasNext()) {
                                                            n6lVar = (n6l) it3.next();
                                                            it3 = it3;
                                                            if ("_fx".equals(n6lVar.y())) {
                                                                it3.remove();
                                                                z5 = true;
                                                            } else if ("_f".equals(n6lVar.y())) {
                                                                l0();
                                                                v6lVarN0 = ybl.n0("_pfo", n6lVar);
                                                                if (v6lVarN0 != null) {
                                                                    lValueOf = Long.valueOf(v6lVarN0.y());
                                                                }
                                                                l0();
                                                                v6lVarN1 = ybl.n0("_uwa", n6lVar);
                                                                if (v6lVarN1 != null) {
                                                                    lValueOf2 = Long.valueOf(v6lVarN1.y());
                                                                }
                                                            } else {
                                                                it3 = it3;
                                                            }
                                                            z6 = true;
                                                        }
                                                        if (z5) {
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).f0();
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).e0(arrayList5);
                                                        }
                                                        if (z6) {
                                                            v(i7lVar.o(), true, lValueOf, lValueOf2);
                                                        }
                                                    } else {
                                                        arrayList5 = new ArrayList(i7lVar.L());
                                                        it3 = arrayList5.iterator();
                                                        z5 = false;
                                                        z6 = false;
                                                        lValueOf = null;
                                                        lValueOf2 = null;
                                                        while (it3.hasNext()) {
                                                            n6lVar = (n6l) it3.next();
                                                            it3 = it3;
                                                            if ("_fx".equals(n6lVar.y())) {
                                                                it3.remove();
                                                                z5 = true;
                                                            } else if ("_f".equals(n6lVar.y())) {
                                                                l0();
                                                                v6lVarN0 = ybl.n0("_pfo", n6lVar);
                                                                if (v6lVarN0 != null) {
                                                                    lValueOf = Long.valueOf(v6lVarN0.y());
                                                                }
                                                                l0();
                                                                v6lVarN1 = ybl.n0("_uwa", n6lVar);
                                                                if (v6lVarN1 != null) {
                                                                    lValueOf2 = Long.valueOf(v6lVarN1.y());
                                                                }
                                                            } else {
                                                                it3 = it3;
                                                            }
                                                            z6 = true;
                                                        }
                                                        if (z5) {
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).f0();
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).e0(arrayList5);
                                                        }
                                                        if (z6) {
                                                            v(i7lVar.o(), true, lValueOf, lValueOf2);
                                                        }
                                                    }
                                                    if (i7lVar.M() == 0) {
                                                        if (g0().j0(str6, z0l.z0)) {
                                                            byte[] bArrA = ((k7l) i7lVar.e()).a();
                                                            W(yblVar);
                                                            long jJ0 = yblVar.J0(bArrA);
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).b1(jJ0);
                                                        }
                                                        b8lVar = dblVarB0.d;
                                                        if (b8lVar != null) {
                                                            i7lVar.c();
                                                            ((k7l) i7lVar.t).n1(b8lVar);
                                                        }
                                                        e7lVarA.c();
                                                        ((g7l) e7lVarA.t).D((k7l) i7lVar.e());
                                                    }
                                                    i++;
                                                    arrayList = arrayList;
                                                    zJ0 = z3;
                                                    str2 = str3;
                                                    size = i8;
                                                    listSubList = list;
                                                    kzkVar2 = kzkVar2;
                                                }
                                                arrayList2 = arrayList;
                                                if (((g7l) e7lVarA.t).u() == 0) {
                                                    q(arrayList2);
                                                    y(false, 204, null, null, str6, Collections.EMPTY_LIST, null);
                                                    return;
                                                }
                                                g7lVar = (g7l) e7lVarA.e();
                                                arrayList3 = new ArrayList();
                                                if (g2lVar == g2l.w) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                g2lVar2 = g2l.v;
                                                if (g2lVar == g2lVar2) {
                                                    it = ((g7l) e7lVarA.e()).t().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (((k7l) it.next()).R()) {
                                                                string = UUID.randomUUID().toString();
                                                                break;
                                                            }
                                                        } else {
                                                            string = null;
                                                            break;
                                                        }
                                                    }
                                                    g7l g7lVar3 = (g7l) e7lVarA.e();
                                                    g().P();
                                                    n0();
                                                    e7lVarB = g7l.B(g7lVar3);
                                                    if (!TextUtils.isEmpty(string)) {
                                                        e7lVarB.c();
                                                        ((g7l) e7lVarB.t).G(string);
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    str4 = (String) c4lVar.E.get(str6);
                                                    if (!TextUtils.isEmpty(str4)) {
                                                        e7lVarB.c();
                                                        ((g7l) e7lVarB.t).H(str4);
                                                    }
                                                    arrayList4 = new ArrayList();
                                                    it2 = g7lVar3.t().iterator();
                                                    while (it2.hasNext()) {
                                                        i7l i7lVarA0 = k7l.a0((k7l) it2.next());
                                                        i7lVarA0.c();
                                                        ((k7l) i7lVarA0.t).X0();
                                                        arrayList4.add((k7l) i7lVarA0.e());
                                                        e7lVarA = e7lVarA;
                                                    }
                                                    e7lVar = e7lVarA;
                                                    e7lVarB.c();
                                                    ((g7l) e7lVarB.t).F();
                                                    e7lVarB.c();
                                                    ((g7l) e7lVarB.t).E(arrayList4);
                                                    h2l h2lVar = d().F;
                                                    if (TextUtils.isEmpty(string)) {
                                                        strX = "null";
                                                    } else {
                                                        strX = ((g7l) e7lVarB.t).x();
                                                    }
                                                    h2lVar.b("[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ", strX);
                                                    g7lVar2 = (g7l) e7lVarB.e();
                                                    if (!TextUtils.isEmpty(string)) {
                                                        g7l g7lVar4 = (g7l) e7lVar.e();
                                                        g().P();
                                                        n0();
                                                        e7lVarA2 = g7l.A();
                                                        d().F.b("[sgtm] Processing Google Signal, sgtmJoinId:", string);
                                                        e7lVarA2.c();
                                                        ((g7l) e7lVarA2.t).G(string);
                                                        for (k7l k7lVar4 : g7lVar4.t()) {
                                                            i7l i7lVarZ = k7l.Z();
                                                            i7lVarZ.G(k7lVar4.S());
                                                            int iP0 = k7lVar4.P0();
                                                            i7lVarZ.c();
                                                            ((k7l) i7lVarZ.t).l1(iP0);
                                                            e7lVarA2.c();
                                                            ((g7l) e7lVarA2.t).D((k7l) i7lVarZ.e());
                                                        }
                                                        g7l g7lVar5 = (g7l) e7lVarA2.e();
                                                        c4l c4lVar2 = eblVar.t.q;
                                                        W(c4lVar2);
                                                        c4lVar2.P();
                                                        c4lVar2.f0(str6);
                                                        str5 = (String) c4lVar2.E.get(str6);
                                                        zIsEmpty = TextUtils.isEmpty(str5);
                                                        g2lVar3 = g2l.u;
                                                        g2lVar4 = g2l.x;
                                                        if (zIsEmpty) {
                                                            String str7 = (String) z0l.s.a(null);
                                                            if (z4 != 0) {
                                                                g2lVar5 = g2lVar4;
                                                            } else {
                                                                g2lVar5 = g2lVar3;
                                                            }
                                                            dblVar = new dbl(str7, Collections.EMPTY_MAP, g2lVar5, null);
                                                        } else {
                                                            Uri uri = Uri.parse((String) z0l.s.a(null));
                                                            Uri.Builder builderBuildUpon = uri.buildUpon();
                                                            String authority = uri.getAuthority();
                                                            StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(authority).length());
                                                            sb.append(str5);
                                                            sb.append('.');
                                                            sb.append(authority);
                                                            builderBuildUpon.authority(sb.toString());
                                                            String string2 = builderBuildUpon.build().toString();
                                                            if (z4) {
                                                                g2lVar6 = g2lVar4;
                                                            } else {
                                                                g2lVar6 = g2lVar3;
                                                            }
                                                            dblVar = new dbl(string2, Collections.EMPTY_MAP, g2lVar6, null);
                                                        }
                                                        arrayList3.add(Pair.create(g7lVar5, dblVar));
                                                    }
                                                    if (z4 != 0) {
                                                        e7lVar2 = (e7l) g7lVar2.k();
                                                        for (i2 = 0; i2 < g7lVar2.u(); i2++) {
                                                            i7l i7lVar2 = (i7l) g7lVar2.v(i2).k();
                                                            i7lVar2.c();
                                                            ((k7l) i7lVar2.t).l0();
                                                            i7lVar2.c();
                                                            ((k7l) i7lVar2.t).o1(j);
                                                            e7lVar2.c();
                                                            ((g7l) e7lVar2.t).C(i2, (k7l) i7lVar2.e());
                                                        }
                                                        arrayList3.add(Pair.create((g7l) e7lVar2.e(), dblVarB0));
                                                        q(arrayList2);
                                                        y(false, 204, null, null, str, arrayList3, null);
                                                        if (t(str, str3)) {
                                                            d().F.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                                                            return;
                                                        }
                                                        d().F.b("[sgtm] Sending sgtm batches available notification to app", str);
                                                        Intent intent = new Intent();
                                                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                        intent.setPackage(str);
                                                        U(f4lVar.q, intent);
                                                        return;
                                                    }
                                                    str6 = str;
                                                    g7lVar = g7lVar2;
                                                } else if (z4) {
                                                    z4 = true;
                                                    it = ((g7l) e7lVarA.e()).t().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (((k7l) it.next()).R()) {
                                                                string = UUID.randomUUID().toString();
                                                                break;
                                                            }
                                                        } else {
                                                            string = null;
                                                            break;
                                                        }
                                                    }
                                                    g7l g7lVar6 = (g7l) e7lVarA.e();
                                                    g().P();
                                                    n0();
                                                    e7lVarB = g7l.B(g7lVar6);
                                                    if (!TextUtils.isEmpty(string)) {
                                                        e7lVarB.c();
                                                        ((g7l) e7lVarB.t).G(string);
                                                    }
                                                    W(c4lVar);
                                                    c4lVar.P();
                                                    c4lVar.f0(str6);
                                                    str4 = (String) c4lVar.E.get(str6);
                                                    if (!TextUtils.isEmpty(str4)) {
                                                        e7lVarB.c();
                                                        ((g7l) e7lVarB.t).H(str4);
                                                    }
                                                    arrayList4 = new ArrayList();
                                                    it2 = g7lVar6.t().iterator();
                                                    while (it2.hasNext()) {
                                                        i7l i7lVarA1 = k7l.a0((k7l) it2.next());
                                                        i7lVarA1.c();
                                                        ((k7l) i7lVarA1.t).X0();
                                                        arrayList4.add((k7l) i7lVarA1.e());
                                                        e7lVarA = e7lVarA;
                                                    }
                                                    e7lVar = e7lVarA;
                                                    e7lVarB.c();
                                                    ((g7l) e7lVarB.t).F();
                                                    e7lVarB.c();
                                                    ((g7l) e7lVarB.t).E(arrayList4);
                                                    h2l h2lVar2 = d().F;
                                                    if (TextUtils.isEmpty(string)) {
                                                        strX = "null";
                                                    } else {
                                                        strX = ((g7l) e7lVarB.t).x();
                                                    }
                                                    h2lVar2.b("[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ", strX);
                                                    g7lVar2 = (g7l) e7lVarB.e();
                                                    if (!TextUtils.isEmpty(string)) {
                                                        g7l g7lVar7 = (g7l) e7lVar.e();
                                                        g().P();
                                                        n0();
                                                        e7lVarA2 = g7l.A();
                                                        d().F.b("[sgtm] Processing Google Signal, sgtmJoinId:", string);
                                                        e7lVarA2.c();
                                                        ((g7l) e7lVarA2.t).G(string);
                                                        while (r2.hasNext()) {
                                                            i7l i7lVarZ2 = k7l.Z();
                                                            i7lVarZ2.G(k7lVar4.S());
                                                            int iP1 = k7lVar4.P0();
                                                            i7lVarZ2.c();
                                                            ((k7l) i7lVarZ2.t).l1(iP1);
                                                            e7lVarA2.c();
                                                            ((g7l) e7lVarA2.t).D((k7l) i7lVarZ2.e());
                                                        }
                                                        g7l g7lVar8 = (g7l) e7lVarA2.e();
                                                        c4l c4lVar3 = eblVar.t.q;
                                                        W(c4lVar3);
                                                        c4lVar3.P();
                                                        c4lVar3.f0(str6);
                                                        str5 = (String) c4lVar3.E.get(str6);
                                                        zIsEmpty = TextUtils.isEmpty(str5);
                                                        g2lVar3 = g2l.u;
                                                        g2lVar4 = g2l.x;
                                                        if (zIsEmpty) {
                                                            Uri uri2 = Uri.parse((String) z0l.s.a(null));
                                                            Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                            String authority2 = uri2.getAuthority();
                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(authority2).length());
                                                            sb2.append(str5);
                                                            sb2.append('.');
                                                            sb2.append(authority2);
                                                            builderBuildUpon2.authority(sb2.toString());
                                                            String string3 = builderBuildUpon2.build().toString();
                                                            if (z4) {
                                                                g2lVar6 = g2lVar4;
                                                            } else {
                                                                g2lVar6 = g2lVar3;
                                                            }
                                                            dblVar = new dbl(string3, Collections.EMPTY_MAP, g2lVar6, null);
                                                        } else {
                                                            String str8 = (String) z0l.s.a(null);
                                                            if (z4 != 0) {
                                                                g2lVar5 = g2lVar4;
                                                            } else {
                                                                g2lVar5 = g2lVar3;
                                                            }
                                                            dblVar = new dbl(str8, Collections.EMPTY_MAP, g2lVar5, null);
                                                        }
                                                        arrayList3.add(Pair.create(g7lVar8, dblVar));
                                                    }
                                                    if (z4 != 0) {
                                                        e7lVar2 = (e7l) g7lVar2.k();
                                                        while (i2 < g7lVar2.u()) {
                                                            i7l i7lVar3 = (i7l) g7lVar2.v(i2).k();
                                                            i7lVar3.c();
                                                            ((k7l) i7lVar3.t).l0();
                                                            i7lVar3.c();
                                                            ((k7l) i7lVar3.t).o1(j);
                                                            e7lVar2.c();
                                                            ((g7l) e7lVar2.t).C(i2, (k7l) i7lVar3.e());
                                                        }
                                                        arrayList3.add(Pair.create((g7l) e7lVar2.e(), dblVarB0));
                                                        q(arrayList2);
                                                        y(false, 204, null, null, str, arrayList3, null);
                                                        if (t(str, str3)) {
                                                            d().F.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                                                            return;
                                                        }
                                                        d().F.b("[sgtm] Sending sgtm batches available notification to app", str);
                                                        Intent intent2 = new Intent();
                                                        intent2.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                        intent2.setPackage(str);
                                                        U(f4lVar.q, intent2);
                                                        return;
                                                    }
                                                    str6 = str;
                                                    g7lVar = g7lVar2;
                                                }
                                                u2lVar = this.t;
                                                W(u2lVar);
                                                if (u2lVar.e0()) {
                                                    if (Log.isLoggable(d().f0(), 2)) {
                                                        W(yblVar);
                                                        strB0 = yblVar.B0(g7lVar);
                                                    } else {
                                                        strB0 = null;
                                                    }
                                                    l0();
                                                    byte[] bArrA2 = g7lVar.a();
                                                    q(arrayList2);
                                                    if (g0().j0(null, z0l.Q0)) {
                                                        g().P();
                                                        i3 = 0;
                                                        iU1 = 0;
                                                        for (k7l k7lVar5 : g7lVar.t()) {
                                                            if (k7lVar5.u0() <= 0) {
                                                                i3++;
                                                                iU1 += k7lVar5.U1();
                                                            }
                                                        }
                                                        T(i3, iU1, str6, "sgtm");
                                                    }
                                                    this.A.A.b(j);
                                                    d().F.d("Uploading data. app, uncompressed size, data", str6, Integer.valueOf(bArrA2.length), strB0);
                                                    this.N = true;
                                                    W(u2lVar);
                                                    u2lVar.h0(str6, dblVarB0, g7lVar, new qzk(this, str6, (Object) arrayList3, (byte) 4));
                                                }
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                cursor = cursor2;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                    gZIPInputStream.close();
                                    byteArrayInputStream.close();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    if (arrayList6.isEmpty() || byteArray.length + length <= iMax) {
                                        try {
                                            i7l i7lVar4 = (i7l) ybl.L0(k7l.Z(), byteArray);
                                            if (!arrayList6.isEmpty()) {
                                                k7l k7lVar6 = (k7l) ((Pair) arrayList6.get(0)).first;
                                                k7l k7lVar7 = (k7l) i7lVar4.e();
                                                if (k7lVar6.A0().equals(k7lVar7.A0()) && k7lVar6.G0().equals(k7lVar7.G0()) && k7lVar6.I0() == k7lVar7.I0() && k7lVar6.K0().equals(k7lVar7.K0())) {
                                                    Iterator it5 = k7lVar6.W1().iterator();
                                                    while (true) {
                                                        jZ = -1;
                                                        Iterator it6 = it5;
                                                        if (!it5.hasNext()) {
                                                            k7lVar3 = k7lVar7;
                                                            jZ2 = -1;
                                                            break;
                                                        }
                                                        e8l e8lVar = (e8l) it6.next();
                                                        k7lVar3 = k7lVar7;
                                                        if ("_npa".equals(e8lVar.v())) {
                                                            jZ2 = e8lVar.z();
                                                            break;
                                                        } else {
                                                            it5 = it6;
                                                            k7lVar7 = k7lVar3;
                                                        }
                                                    }
                                                    Iterator it7 = k7lVar3.W1().iterator();
                                                    while (true) {
                                                        if (!it7.hasNext()) {
                                                            j2 = jZ2;
                                                            break;
                                                        }
                                                        e8l e8lVar2 = (e8l) it7.next();
                                                        j2 = jZ2;
                                                        if ("_npa".equals(e8lVar2.v())) {
                                                            jZ = e8lVar2.z();
                                                            break;
                                                        }
                                                        jZ2 = j2;
                                                    }
                                                    if (j2 != jZ) {
                                                    }
                                                }
                                            }
                                            if (!cursorQuery.isNull(2)) {
                                                int i9 = cursorQuery.getInt(2);
                                                i7lVar4.c();
                                                ((k7l) i7lVar4.t).Y0(i9);
                                            }
                                            length += byteArray.length;
                                            arrayList6.add(Pair.create((k7l) i7lVar4.e(), Long.valueOf(j3)));
                                        } catch (IOException e4) {
                                            k2l k2lVar4 = f4lVar2.x;
                                            f4l.m(k2lVar4);
                                            k2lVar4.x.c(k2l.d0(str6), e4, "Failed to merge queued bundle. appId");
                                        }
                                        cursor2 = cursorQuery;
                                        if (cursor2.moveToNext() || length > iMax) {
                                            break;
                                            break;
                                        }
                                        wzkVar2 = wzkVar;
                                        cursorQuery = cursor2;
                                        i5 = 0;
                                        i6 = 1;
                                    }
                                    cursor2 = cursorQuery;
                                    break;
                                } catch (IOException e5) {
                                    e = e5;
                                    cursor2 = cursorQuery;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                wzkVar = wzkVar2;
                            }
                        } catch (IOException e7) {
                            e = e7;
                            wzkVar = wzkVar2;
                            cursor2 = cursorQuery;
                        }
                    }
                    cursor2.close();
                    listSubList = arrayList6;
                } else {
                    listSubList = Collections.EMPTY_LIST;
                    cursorQuery.close();
                }
            } catch (SQLiteException e8) {
                e = e8;
                cursor2 = cursorQuery;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorQuery;
                cursor = cursor2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e9) {
            e = e9;
            cursor2 = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (listSubList.isEmpty()) {
            d().F.b("No bundles to upload. appId", str6);
            return;
        }
        if (g0().j0(str6, z0l.M)) {
            g().P();
            if (this.R != null) {
                d().F.a("Uploading requested multiple times");
                return;
            }
        }
        lzkVarA = a(str);
        kzkVar = kzk.t;
        if (lzkVarA.i(kzkVar)) {
            it4 = listSubList.iterator();
            while (true) {
                if (it4.hasNext()) {
                    strZ2 = null;
                    break;
                }
                k7lVar2 = (k7l) ((Pair) it4.next()).first;
                if (!k7lVar2.z().isEmpty()) {
                    strZ2 = k7lVar2.z();
                    break;
                }
            }
            if (strZ2 != null) {
                for (i4 = 0; i4 < listSubList.size(); i4++) {
                    k7lVar = (k7l) ((Pair) listSubList.get(i4)).first;
                    if (k7lVar.z().isEmpty() && !k7lVar.z().equals(strZ2)) {
                        listSubList = listSubList.subList(0, i4);
                        break;
                    }
                }
            }
        }
        e7lVarA = g7l.A();
        size = listSubList.size();
        arrayList = new ArrayList(listSubList.size());
        if ("1".equals(g0().v.b(str6, "gaia_collection_enabled")) || !a(str).i(kzkVar)) {
            z = false;
        } else {
            z = true;
        }
        zI = a(str).i(kzkVar);
        lzk lzkVarA3 = a(str);
        kzkVar2 = kzk.u;
        zI2 = lzkVarA3.i(kzkVar2);
        zJ0 = g0().j0(str6, z0l.L0);
        eblVar = this.B;
        dblVarB0 = eblVar.b0(str6);
        str2 = dblVarB0.a;
        g2lVar = dblVarB0.c;
        z2 = z;
        i = 0;
        while (true) {
            c4lVar = this.q;
            z3 = zJ0;
            yblVar = this.y;
            str3 = str2;
            f4lVar = this.E;
            if (i < size) {
                break;
                break;
            }
            int i10 = size;
            i7lVar = (i7l) ((k7l) ((Pair) listSubList.get(i)).first).k();
            List list2 = listSubList;
            arrayList.add((Long) ((Pair) listSubList.get(i)).second);
            g0().f0();
            i7lVar.c();
            ((k7l) i7lVar.t).A1();
            i7lVar.c();
            ((k7l) i7lVar.t).k0(j);
            f4lVar.getClass();
            i7lVar.c();
            ((k7l) i7lVar.t).M1();
            if (!z2) {
                if (!((k7l) i7lVar.t).S().isEmpty()) {
                    d().F.b("dsid is cleared since it's not enabled to upload", str6);
                }
                i7lVar.c();
                ((k7l) i7lVar.t).X0();
            }
            if (!zI) {
                i7lVar.c();
                ((k7l) i7lVar.t).C1();
                i7lVar.c();
                ((k7l) i7lVar.t).E1();
            }
            if (!zI2) {
                i7lVar.c();
                ((k7l) i7lVar.t).G1();
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            ve0Var = c4lVar.w;
            set = (Set) ve0Var.get(str6);
            if (set != null) {
                i7lVar.c();
                ((k7l) i7lVar.t).f1(set);
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            if (ve0Var.get(str6) != null && (((Set) ve0Var.get(str6)).contains("device_model") || ((Set) ve0Var.get(str6)).contains("device_info"))) {
                i7lVar.c();
                ((k7l) i7lVar.t).t1();
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            if (ve0Var.get(str6) != null && (((Set) ve0Var.get(str6)).contains("os_version") || ((Set) ve0Var.get(str6)).contains("device_info"))) {
                strK2 = ((k7l) i7lVar.t).k2();
                if (!TextUtils.isEmpty(strK2) && (iIndexOf = strK2.indexOf(".")) != -1) {
                    String strSubstring2 = strK2.substring(0, iIndexOf);
                    i7lVar.c();
                    ((k7l) i7lVar.t).r1(strSubstring2);
                }
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            if (ve0Var.get(str6) != null && ((Set) ve0Var.get(str6)).contains("user_id") && (iM0 = ybl.M0("_id", i7lVar)) != -1) {
                i7lVar.c();
                ((k7l) i7lVar.t).j0(iM0);
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            if (ve0Var.get(str6) != null && ((Set) ve0Var.get(str6)).contains("google_signals")) {
                if (!((k7l) i7lVar.t).S().isEmpty()) {
                    d().F.b("dsid is cleared due to data control", str6);
                }
                i7lVar.c();
                ((k7l) i7lVar.t).X0();
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            if (ve0Var.get(str6) == null && ((Set) ve0Var.get(str6)).contains("app_instance_id")) {
                i7lVar.c();
                ((k7l) i7lVar.t).G1();
                if (a(str).i(kzkVar2)) {
                    HashMap map = this.W;
                    lbl lblVar2 = (lbl) map.get(str6);
                    if (lblVar2 != null) {
                        long jG0 = g0().g0(str6, z0l.t0) + lblVar2.b;
                        e().getClass();
                        if (jG0 >= SystemClock.elapsedRealtime()) {
                            lblVar = lblVar2;
                        } else {
                            byte[] bArr2 = new byte[16];
                            m0().d1().nextBytes(bArr2);
                            lblVar = new lbl(this, String.format(Locale.US, "%032x", new BigInteger(1, bArr2)));
                            map.put(str6, lblVar);
                        }
                    } else {
                        byte[] bArr3 = new byte[16];
                        m0().d1().nextBytes(bArr3);
                        lblVar = new lbl(this, String.format(Locale.US, "%032x", new BigInteger(1, bArr3)));
                        map.put(str6, lblVar);
                    }
                    String str9 = lblVar.a;
                    i7lVar.c();
                    ((k7l) i7lVar.t).g1(str9);
                } else {
                    kzkVar2 = kzkVar2;
                }
            } else {
                kzkVar2 = kzkVar2;
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            if (ve0Var.get(str6) != null && ((Set) ve0Var.get(str6)).contains("enhanced_user_id")) {
                i7lVar.c();
                ((k7l) i7lVar.t).e1();
            }
            if (!z3) {
                i7lVar.c();
                ((k7l) i7lVar.t).e1();
            }
            if (!zI2) {
                i7lVar.c();
                ((k7l) i7lVar.t).O1();
            }
            strZ = ((k7l) i7lVar.t).z();
            if (TextUtils.isEmpty(strZ) || strZ.equals("00000000-0000-0000-0000-000000000000")) {
                arrayList5 = new ArrayList(i7lVar.L());
                it3 = arrayList5.iterator();
                z5 = false;
                z6 = false;
                lValueOf = null;
                lValueOf2 = null;
                while (it3.hasNext()) {
                    n6lVar = (n6l) it3.next();
                    it3 = it3;
                    if ("_fx".equals(n6lVar.y())) {
                        it3.remove();
                        z5 = true;
                    } else if ("_f".equals(n6lVar.y())) {
                        l0();
                        v6lVarN0 = ybl.n0("_pfo", n6lVar);
                        if (v6lVarN0 != null) {
                            lValueOf = Long.valueOf(v6lVarN0.y());
                        }
                        l0();
                        v6lVarN1 = ybl.n0("_uwa", n6lVar);
                        if (v6lVarN1 != null) {
                            lValueOf2 = Long.valueOf(v6lVarN1.y());
                        }
                    } else {
                        it3 = it3;
                    }
                    z6 = true;
                }
                if (z5) {
                    i7lVar.c();
                    ((k7l) i7lVar.t).f0();
                    i7lVar.c();
                    ((k7l) i7lVar.t).e0(arrayList5);
                }
                if (z6) {
                    v(i7lVar.o(), true, lValueOf, lValueOf2);
                }
            }
            if (i7lVar.M() == 0) {
                if (g0().j0(str6, z0l.z0)) {
                    byte[] bArrA3 = ((k7l) i7lVar.e()).a();
                    W(yblVar);
                    long jJ1 = yblVar.J0(bArrA3);
                    i7lVar.c();
                    ((k7l) i7lVar.t).b1(jJ1);
                }
                b8lVar = dblVarB0.d;
                if (b8lVar != null) {
                    i7lVar.c();
                    ((k7l) i7lVar.t).n1(b8lVar);
                }
                e7lVarA.c();
                ((g7l) e7lVarA.t).D((k7l) i7lVar.e());
            }
            i++;
            arrayList = arrayList;
            zJ0 = z3;
            str2 = str3;
            size = i10;
            listSubList = list2;
            kzkVar2 = kzkVar2;
        }
        arrayList2 = arrayList;
        if (((g7l) e7lVarA.t).u() == 0) {
            q(arrayList2);
            y(false, 204, null, null, str6, Collections.EMPTY_LIST, null);
            return;
        }
        g7lVar = (g7l) e7lVarA.e();
        arrayList3 = new ArrayList();
        if (g2lVar == g2l.w) {
            z4 = true;
        } else {
            z4 = false;
        }
        g2lVar2 = g2l.v;
        if (g2lVar == g2lVar2) {
            it = ((g7l) e7lVarA.e()).t().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((k7l) it.next()).R()) {
                        string = UUID.randomUUID().toString();
                        break;
                    }
                } else {
                    string = null;
                    break;
                }
            }
            g7l g7lVar9 = (g7l) e7lVarA.e();
            g().P();
            n0();
            e7lVarB = g7l.B(g7lVar9);
            if (!TextUtils.isEmpty(string)) {
                e7lVarB.c();
                ((g7l) e7lVarB.t).G(string);
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            str4 = (String) c4lVar.E.get(str6);
            if (!TextUtils.isEmpty(str4)) {
                e7lVarB.c();
                ((g7l) e7lVarB.t).H(str4);
            }
            arrayList4 = new ArrayList();
            it2 = g7lVar9.t().iterator();
            while (it2.hasNext()) {
                i7l i7lVarA2 = k7l.a0((k7l) it2.next());
                i7lVarA2.c();
                ((k7l) i7lVarA2.t).X0();
                arrayList4.add((k7l) i7lVarA2.e());
                e7lVarA = e7lVarA;
            }
            e7lVar = e7lVarA;
            e7lVarB.c();
            ((g7l) e7lVarB.t).F();
            e7lVarB.c();
            ((g7l) e7lVarB.t).E(arrayList4);
            h2l h2lVar3 = d().F;
            if (TextUtils.isEmpty(string)) {
                strX = "null";
            } else {
                strX = ((g7l) e7lVarB.t).x();
            }
            h2lVar3.b("[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ", strX);
            g7lVar2 = (g7l) e7lVarB.e();
            if (!TextUtils.isEmpty(string)) {
                g7l g7lVar10 = (g7l) e7lVar.e();
                g().P();
                n0();
                e7lVarA2 = g7l.A();
                d().F.b("[sgtm] Processing Google Signal, sgtmJoinId:", string);
                e7lVarA2.c();
                ((g7l) e7lVarA2.t).G(string);
                while (r2.hasNext()) {
                    i7l i7lVarZ3 = k7l.Z();
                    i7lVarZ3.G(k7lVar4.S());
                    int iP2 = k7lVar4.P0();
                    i7lVarZ3.c();
                    ((k7l) i7lVarZ3.t).l1(iP2);
                    e7lVarA2.c();
                    ((g7l) e7lVarA2.t).D((k7l) i7lVarZ3.e());
                }
                g7l g7lVar11 = (g7l) e7lVarA2.e();
                c4l c4lVar4 = eblVar.t.q;
                W(c4lVar4);
                c4lVar4.P();
                c4lVar4.f0(str6);
                str5 = (String) c4lVar4.E.get(str6);
                zIsEmpty = TextUtils.isEmpty(str5);
                g2lVar3 = g2l.u;
                g2lVar4 = g2l.x;
                if (zIsEmpty) {
                    Uri uri3 = Uri.parse((String) z0l.s.a(null));
                    Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                    String authority3 = uri3.getAuthority();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(authority3).length());
                    sb3.append(str5);
                    sb3.append('.');
                    sb3.append(authority3);
                    builderBuildUpon3.authority(sb3.toString());
                    String string4 = builderBuildUpon3.build().toString();
                    if (z4) {
                        g2lVar6 = g2lVar4;
                    } else {
                        g2lVar6 = g2lVar3;
                    }
                    dblVar = new dbl(string4, Collections.EMPTY_MAP, g2lVar6, null);
                } else {
                    String str10 = (String) z0l.s.a(null);
                    if (z4 != 0) {
                        g2lVar5 = g2lVar4;
                    } else {
                        g2lVar5 = g2lVar3;
                    }
                    dblVar = new dbl(str10, Collections.EMPTY_MAP, g2lVar5, null);
                }
                arrayList3.add(Pair.create(g7lVar11, dblVar));
            }
            if (z4 != 0) {
                e7lVar2 = (e7l) g7lVar2.k();
                while (i2 < g7lVar2.u()) {
                    i7l i7lVar5 = (i7l) g7lVar2.v(i2).k();
                    i7lVar5.c();
                    ((k7l) i7lVar5.t).l0();
                    i7lVar5.c();
                    ((k7l) i7lVar5.t).o1(j);
                    e7lVar2.c();
                    ((g7l) e7lVar2.t).C(i2, (k7l) i7lVar5.e());
                }
                arrayList3.add(Pair.create((g7l) e7lVar2.e(), dblVarB0));
                q(arrayList2);
                y(false, 204, null, null, str, arrayList3, null);
                if (t(str, str3)) {
                    d().F.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                    return;
                }
                d().F.b("[sgtm] Sending sgtm batches available notification to app", str);
                Intent intent3 = new Intent();
                intent3.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                intent3.setPackage(str);
                U(f4lVar.q, intent3);
                return;
            }
            str6 = str;
            g7lVar = g7lVar2;
        } else if (z4) {
            z4 = true;
            it = ((g7l) e7lVarA.e()).t().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((k7l) it.next()).R()) {
                        string = UUID.randomUUID().toString();
                        break;
                    }
                } else {
                    string = null;
                    break;
                }
            }
            g7l g7lVar12 = (g7l) e7lVarA.e();
            g().P();
            n0();
            e7lVarB = g7l.B(g7lVar12);
            if (!TextUtils.isEmpty(string)) {
                e7lVarB.c();
                ((g7l) e7lVarB.t).G(string);
            }
            W(c4lVar);
            c4lVar.P();
            c4lVar.f0(str6);
            str4 = (String) c4lVar.E.get(str6);
            if (!TextUtils.isEmpty(str4)) {
                e7lVarB.c();
                ((g7l) e7lVarB.t).H(str4);
            }
            arrayList4 = new ArrayList();
            it2 = g7lVar12.t().iterator();
            while (it2.hasNext()) {
                i7l i7lVarA3 = k7l.a0((k7l) it2.next());
                i7lVarA3.c();
                ((k7l) i7lVarA3.t).X0();
                arrayList4.add((k7l) i7lVarA3.e());
                e7lVarA = e7lVarA;
            }
            e7lVar = e7lVarA;
            e7lVarB.c();
            ((g7l) e7lVarB.t).F();
            e7lVarB.c();
            ((g7l) e7lVarB.t).E(arrayList4);
            h2l h2lVar4 = d().F;
            if (TextUtils.isEmpty(string)) {
                strX = "null";
            } else {
                strX = ((g7l) e7lVarB.t).x();
            }
            h2lVar4.b("[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ", strX);
            g7lVar2 = (g7l) e7lVarB.e();
            if (!TextUtils.isEmpty(string)) {
                g7l g7lVar13 = (g7l) e7lVar.e();
                g().P();
                n0();
                e7lVarA2 = g7l.A();
                d().F.b("[sgtm] Processing Google Signal, sgtmJoinId:", string);
                e7lVarA2.c();
                ((g7l) e7lVarA2.t).G(string);
                while (r2.hasNext()) {
                    i7l i7lVarZ4 = k7l.Z();
                    i7lVarZ4.G(k7lVar4.S());
                    int iP3 = k7lVar4.P0();
                    i7lVarZ4.c();
                    ((k7l) i7lVarZ4.t).l1(iP3);
                    e7lVarA2.c();
                    ((g7l) e7lVarA2.t).D((k7l) i7lVarZ4.e());
                }
                g7l g7lVar14 = (g7l) e7lVarA2.e();
                c4l c4lVar5 = eblVar.t.q;
                W(c4lVar5);
                c4lVar5.P();
                c4lVar5.f0(str6);
                str5 = (String) c4lVar5.E.get(str6);
                zIsEmpty = TextUtils.isEmpty(str5);
                g2lVar3 = g2l.u;
                g2lVar4 = g2l.x;
                if (zIsEmpty) {
                    Uri uri4 = Uri.parse((String) z0l.s.a(null));
                    Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                    String authority4 = uri4.getAuthority();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(authority4).length());
                    sb4.append(str5);
                    sb4.append('.');
                    sb4.append(authority4);
                    builderBuildUpon4.authority(sb4.toString());
                    String string5 = builderBuildUpon4.build().toString();
                    if (z4) {
                        g2lVar6 = g2lVar4;
                    } else {
                        g2lVar6 = g2lVar3;
                    }
                    dblVar = new dbl(string5, Collections.EMPTY_MAP, g2lVar6, null);
                } else {
                    String str11 = (String) z0l.s.a(null);
                    if (z4 != 0) {
                        g2lVar5 = g2lVar4;
                    } else {
                        g2lVar5 = g2lVar3;
                    }
                    dblVar = new dbl(str11, Collections.EMPTY_MAP, g2lVar5, null);
                }
                arrayList3.add(Pair.create(g7lVar14, dblVar));
            }
            if (z4 != 0) {
                e7lVar2 = (e7l) g7lVar2.k();
                while (i2 < g7lVar2.u()) {
                    i7l i7lVar6 = (i7l) g7lVar2.v(i2).k();
                    i7lVar6.c();
                    ((k7l) i7lVar6.t).l0();
                    i7lVar6.c();
                    ((k7l) i7lVar6.t).o1(j);
                    e7lVar2.c();
                    ((g7l) e7lVar2.t).C(i2, (k7l) i7lVar6.e());
                }
                arrayList3.add(Pair.create((g7l) e7lVar2.e(), dblVarB0));
                q(arrayList2);
                y(false, 204, null, null, str, arrayList3, null);
                if (t(str, str3)) {
                    d().F.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                    return;
                }
                d().F.b("[sgtm] Sending sgtm batches available notification to app", str);
                Intent intent4 = new Intent();
                intent4.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                intent4.setPackage(str);
                U(f4lVar.q, intent4);
                return;
            }
            str6 = str;
            g7lVar = g7lVar2;
        }
        u2lVar = this.t;
        W(u2lVar);
        if (u2lVar.e0()) {
            return;
        }
        if (Log.isLoggable(d().f0(), 2)) {
            W(yblVar);
            strB0 = yblVar.B0(g7lVar);
        } else {
            strB0 = null;
        }
        l0();
        byte[] bArrA4 = g7lVar.a();
        q(arrayList2);
        if (g0().j0(null, z0l.Q0) && g0().j0(null, z0l.a1) && g2lVar == g2lVar2) {
            g().P();
            i3 = 0;
            iU1 = 0;
            while (r0.hasNext()) {
                if (k7lVar5.u0() <= 0) {
                    i3++;
                    iU1 += k7lVar5.U1();
                }
            }
            T(i3, iU1, str6, "sgtm");
        }
        this.A.A.b(j);
        d().F.d("Uploading data. app, uncompressed size, data", str6, Integer.valueOf(bArrA4.length), strB0);
        this.N = true;
        W(u2lVar);
        u2lVar.h0(str6, dblVarB0, g7lVar, new qzk(this, str6, (Object) arrayList3, (byte) 4));
    }

    public final hzk s0(String str, hzk hzkVar, lzk lzkVar, vmb vmbVar) {
        kzk kzkVarK0;
        izk izkVarE0;
        c4l c4lVar = this.q;
        W(c4lVar);
        i4l i4lVarQ0 = c4lVar.q0(str);
        int i = 90;
        izk izkVar = izk.v;
        kzk kzkVar = kzk.v;
        if (i4lVarQ0 == null) {
            if (hzkVar.a() == izkVar) {
                i = hzkVar.a;
                vmbVar.s(kzkVar, i);
            } else {
                vmbVar.t(kzkVar, fzk.FAILSAFE);
            }
            return new hzk(Boolean.FALSE, i, Boolean.TRUE, "-");
        }
        izk izkVarA = hzkVar.a();
        izk izkVar2 = izk.w;
        if (izkVarA == izkVar2 || izkVarA == izkVar) {
            i = hzkVar.a;
            vmbVar.s(kzkVar, i);
        } else {
            izk izkVar3 = izk.u;
            izk izkVar4 = izk.t;
            if (izkVarA != izkVar3 || (izkVarE0 = c4lVar.e0(str, kzkVar)) == izkVar4) {
                c4lVar.P();
                c4lVar.f0(str);
                i4l i4lVarQ1 = c4lVar.q0(str);
                if (i4lVarQ1 == null) {
                    kzkVarK0 = null;
                    break;
                }
                Iterator it = i4lVarQ1.u().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        kzkVarK0 = null;
                        break;
                    }
                    y3l y3lVar = (y3l) it.next();
                    if (kzkVar == c4l.k0(y3lVar.t())) {
                        kzkVarK0 = c4l.k0(y3lVar.u());
                        break;
                    }
                }
                EnumMap enumMap = lzkVar.a;
                kzk kzkVar2 = kzk.t;
                izk izkVar5 = (izk) enumMap.get(kzkVar2);
                if (izkVar5 != null) {
                    izkVar4 = izkVar5;
                }
                boolean z = izkVar4 == izkVar2 || izkVar4 == izkVar;
                if (kzkVarK0 == kzkVar2 && z) {
                    vmbVar.t(kzkVar, fzk.REMOTE_DELEGATION);
                    izkVarA = izkVar4;
                } else {
                    vmbVar.t(kzkVar, fzk.REMOTE_DEFAULT);
                    izkVarA = true != c4lVar.p0(str, kzkVar) ? izkVar : izkVar2;
                }
            } else {
                vmbVar.t(kzkVar, fzk.REMOTE_ENFORCED_DEFAULT);
                izkVarA = izkVarE0;
            }
        }
        c4lVar.P();
        c4lVar.f0(str);
        i4l i4lVarQ2 = c4lVar.q0(str);
        boolean z2 = i4lVarQ2 == null || !i4lVarQ2.w() || i4lVarQ2.x();
        W(c4lVar);
        c4lVar.P();
        c4lVar.f0(str);
        TreeSet treeSet = new TreeSet();
        i4l i4lVarQ3 = c4lVar.q0(str);
        if (i4lVarQ3 != null) {
            Iterator it2 = i4lVarQ3.v().iterator();
            while (it2.hasNext()) {
                treeSet.add(((e4l) it2.next()).t());
            }
        }
        if (izkVarA == izkVar || treeSet.isEmpty()) {
            return new hzk(Boolean.FALSE, i, Boolean.valueOf(z2), "-");
        }
        return new hzk(Boolean.TRUE, i, Boolean.valueOf(z2), z2 ? TextUtils.join("", treeSet) : "");
    }

    public final boolean t(String str, String str2) throws Throwable {
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(str);
        HashMap map = this.X;
        if (f0lVarG1 != null && m0().H0(str, f0lVarG1.G())) {
            map.remove(str2);
            return true;
        }
        nbl nblVar = (nbl) map.get(str2);
        if (nblVar != null) {
            nblVar.a.e().getClass();
            if (System.currentTimeMillis() < nblVar.c) {
                return false;
            }
        }
        return true;
    }

    public final void u(String str) {
        g().P();
        n0();
        this.O = true;
        try {
            f4l f4lVar = this.E;
            f4lVar.getClass();
            Boolean bool = f4lVar.o().w;
            if (bool == null) {
                d().A.a("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                d().x.a("Upload called in the client side when service should be used");
            } else if (this.H > 0) {
                O();
            } else {
                u2l u2lVar = this.t;
                W(u2lVar);
                if (u2lVar.e0()) {
                    wzk wzkVar = this.u;
                    W(wzkVar);
                    if (wzkVar.k0(str)) {
                        wzk wzkVar2 = this.u;
                        W(wzkVar2);
                        ual.m(str);
                        wzkVar2.P();
                        wzkVar2.b0();
                        List listJ0 = wzkVar2.j0(str, yal.d(g2l.u), 1);
                        wbl wblVar = listJ0.isEmpty() ? null : (wbl) listJ0.get(0);
                        if (wblVar != null) {
                            g7l g7lVar = wblVar.c;
                            d().F.d("[sgtm] Uploading data from upload queue. appId, type, url", str, wblVar.f, wblVar.d);
                            byte[] bArrA = g7lVar.a();
                            if (Log.isLoggable(d().f0(), 2)) {
                                ybl yblVar = this.y;
                                W(yblVar);
                                d().F.d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrA.length), yblVar.B0(g7lVar));
                            }
                            dbl dblVar = new dbl(wblVar.d, wblVar.e, wblVar.f, null);
                            this.N = true;
                            u2l u2lVar2 = this.t;
                            W(u2lVar2);
                            u2lVar2.h0(str, dblVar, g7lVar, new qzk(this, str, (Object) wblVar, (byte) 5));
                        }
                    } else {
                        d().F.b("[sgtm] Upload queue has no batches for appId", str);
                    }
                } else {
                    d().F.a("Network not connected, ignoring upload request");
                    O();
                }
            }
        } finally {
            this.O = false;
            P();
        }
    }

    public final void v(String str, boolean z, Long l, Long l2) throws Throwable {
        wzk wzkVar = this.u;
        W(wzkVar);
        f0l f0lVarG1 = wzkVar.g1(str);
        if (f0lVarG1 != null) {
            f4l f4lVar = f0lVarG1.a;
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.P();
            f0lVarG1.U |= f0lVarG1.y != z;
            f0lVarG1.y = z;
            n0l n0lVar2 = f4lVar.y;
            f4l.m(n0lVar2);
            n0lVar2.P();
            f0lVarG1.U |= !Objects.equals(f0lVarG1.z, l);
            f0lVarG1.z = l;
            n0l n0lVar3 = f4lVar.y;
            f4l.m(n0lVar3);
            n0lVar3.P();
            f0lVarG1.U |= !Objects.equals(f0lVarG1.A, l2);
            f0lVarG1.A = l2;
            if (f0lVarG1.o()) {
                wzk wzkVar2 = this.u;
                W(wzkVar2);
                wzkVar2.f0(f0lVarG1, false);
            }
        }
    }

    public final void w(String str, t6l t6lVar, Bundle bundle, String str2) {
        int iE0;
        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si", "deep_link_url"));
        if (gcl.G0(((v6l) t6lVar.t).u()) || gcl.G0(str)) {
            iE0 = g0().e0(str2, true);
        } else {
            zrk zrkVarG0 = g0();
            zrkVarG0.getClass();
            iE0 = Math.max(Math.min(zrkVarG0.h0(str2, z0l.q0), 500), 100);
        }
        long j = iE0;
        long jCodePointCount = ((v6l) t6lVar.t).w().codePointCount(0, ((v6l) t6lVar.t).w().length());
        m0();
        String strU = ((v6l) t6lVar.t).u();
        g0();
        String strJ0 = gcl.j0(40, strU, true);
        if (jCodePointCount <= j || listUnmodifiableList.contains(((v6l) t6lVar.t).u())) {
            return;
        }
        if ("_ev".equals(((v6l) t6lVar.t).u())) {
            m0();
            bundle.putString("_ev", gcl.j0(g0().e0(str2, true), ((v6l) t6lVar.t).w(), true));
            return;
        }
        d().C.c(strJ0, Long.valueOf(jCodePointCount), "Param value is too long; discarded. Name, value length");
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strJ0);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(((v6l) t6lVar.t).u());
    }

    public final boolean x(k6l k6lVar) {
        ArrayList arrayList = new ArrayList(k6lVar.h());
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ("value".equals(((v6l) arrayList.get(i3)).u())) {
                i = i3;
            } else if ("currency".equals(((v6l) arrayList.get(i3)).u())) {
                i2 = i3;
            }
        }
        if (i == -1) {
            if (!"_iap".equals(k6lVar.n())) {
                return true;
            }
            D(k6lVar, "_c");
            C(k6lVar, 18, "value");
            return false;
        }
        if (!((v6l) arrayList.get(i)).x() && !((v6l) arrayList.get(i)).B()) {
            d().C.a("Value must be specified with a numeric type.");
            k6lVar.m(i);
            D(k6lVar, "_c");
            C(k6lVar, 18, "value");
            return false;
        }
        if (i2 != -1) {
            String strW = ((v6l) arrayList.get(i2)).w();
            if (strW.length() == 3) {
                int iCharCount = 0;
                while (iCharCount < strW.length()) {
                    int iCodePointAt = strW.codePointAt(iCharCount);
                    if (Character.isLetter(iCodePointAt)) {
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return true;
            }
        }
        d().C.a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
        k6lVar.m(i);
        D(k6lVar, "_c");
        C(k6lVar, 19, "currency");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b4 A[Catch: SQLiteException -> 0x02df, all -> 0x0310, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x02b8 A[Catch: SQLiteException -> 0x02df, all -> 0x0310, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02c1 A[Catch: SQLiteException -> 0x02df, all -> 0x0310, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02cb A[Catch: SQLiteException -> 0x02df, all -> 0x0310, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0158 A[EDGE_INSN: B:128:0x0158->B:52:0x0158 BREAK  A[LOOP:0: B:36:0x00ff->B:133:0x00ff], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00ff A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0097 A[Catch: all -> 0x0310, PHI: r0
      0x0097: PHI (r0v4 int) = (r0v0 int), (r0v41 int) binds: [B:8:0x002c, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0310, blocks: (B:7:0x001a, B:22:0x0097, B:27:0x00c2, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3, B:112:0x02e0, B:24:0x00ac, B:29:0x00d0), top: B:120:0x001a, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d0 A[Catch: all -> 0x00e1, SQLiteException -> 0x02df, TRY_ENTER, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3 A[Catch: SQLiteException -> 0x02df, all -> 0x0310, TRY_ENTER, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0109 A[Catch: all -> 0x02d5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0129 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0163 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x018d A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d0 A[Catch: all -> 0x02d5, LOOP:2: B:67:0x01ca->B:69:0x01d0, LOOP_END, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ff A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0223 A[Catch: all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0239 A[Catch: all -> 0x02d5, TRY_LEAVE, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0266 A[Catch: SQLiteException -> 0x026e, all -> 0x02d5, TryCatch #2 {all -> 0x02d5, blocks: (B:35:0x00f6, B:36:0x00ff, B:39:0x0109, B:42:0x011d, B:44:0x0129, B:45:0x012b, B:49:0x0142, B:51:0x014c, B:52:0x0158, B:53:0x015d, B:55:0x0163, B:57:0x0176, B:59:0x018d, B:60:0x018f, B:62:0x01a8, B:66:0x01b8, B:67:0x01ca, B:69:0x01d0, B:70:0x01dc, B:72:0x01e3, B:74:0x01ff, B:76:0x0223, B:77:0x0232, B:79:0x0239, B:80:0x0241, B:81:0x025c, B:83:0x0266, B:84:0x026d, B:86:0x026f, B:87:0x027f, B:89:0x0281, B:91:0x0285, B:94:0x028d, B:95:0x028e), top: B:122:0x00f6, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02a9 A[Catch: SQLiteException -> 0x02df, all -> 0x0310, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:24:0x00ac, B:27:0x00c2, B:29:0x00d0, B:34:0x00ee, B:96:0x0296, B:98:0x02a9, B:100:0x02b4, B:107:0x02d0, B:101:0x02b8, B:103:0x02c1, B:105:0x02c7, B:106:0x02cb, B:109:0x02d6, B:110:0x02de, B:33:0x00e3), top: B:125:0x00ac, outer: #0 }] */
    public final void y(boolean z, int i, IOException iOException, byte[] bArr, String str, List list, Map map) {
        boolean z2;
        byte[] bArr2;
        Integer numValueOf;
        boolean z3;
        HashMap map2;
        Iterator it;
        boolean zHasNext;
        g2l g2lVar;
        Iterator it2;
        List listJ0;
        int size;
        int i2;
        wzk wzkVar;
        Long l;
        wzk wzkVar2;
        long jLongValue;
        long j;
        g7l g7lVar;
        dbl dblVar;
        Map map3;
        Iterator it3;
        int iU1;
        g7l g7lVar2;
        dbl dblVar2;
        g2l g2lVar2;
        g2l g2lVar3;
        Map map4;
        int i3 = i;
        u2l u2lVar = this.t;
        g().P();
        n0();
        if (bArr == null) {
            try {
                bArr2 = new byte[0];
            } catch (Throwable th) {
                th = th;
                z2 = false;
                this.N = z2;
                P();
                throw th;
            }
        } else {
            bArr2 = bArr;
        }
        try {
            ybl yblVar = this.y;
            W(yblVar);
            yblVar.i0(map);
            ArrayList arrayList = this.R;
            ual.p(arrayList);
            this.R = null;
            if (z) {
                if (i3 == 200) {
                    if (iOException != null) {
                        h2l h2lVar = d().F;
                        numValueOf = Integer.valueOf(i3);
                        h2lVar.c(numValueOf, Boolean.valueOf(z), "Network upload successful with code, uploadAttempted");
                        if (z) {
                            e3l e3lVar = this.A.z;
                            e().getClass();
                            e3lVar.b(System.currentTimeMillis());
                        }
                        this.A.A.b(0L);
                        O();
                        if (z) {
                            d().F.c(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                        } else {
                            d().F.a("Purged empty bundles");
                        }
                        wzk wzkVar3 = this.u;
                        W(wzkVar3);
                        wzkVar3.P0();
                        map2 = new HashMap();
                        it = list.iterator();
                        while (true) {
                            zHasNext = it.hasNext();
                            g2lVar = g2l.w;
                            if (!zHasNext) {
                                break;
                                break;
                            }
                            Pair pair = (Pair) it.next();
                            g7lVar2 = (g7l) pair.first;
                            dblVar2 = (dbl) pair.second;
                            g2lVar2 = dblVar2.c;
                            g2lVar3 = dblVar2.c;
                            if (g2lVar2 != g2lVar) {
                                wzk wzkVar4 = this.u;
                                W(wzkVar4);
                                String str2 = dblVar2.a;
                                map4 = dblVar2.b;
                                if (map4 == null) {
                                    map4 = Collections.EMPTY_MAP;
                                }
                                long jI0 = wzkVar4.i0(str, g7lVar2, str2, map4, g2lVar3, null);
                                if (g2lVar3 != g2l.x) {
                                }
                            }
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair pair2 = (Pair) it2.next();
                            g7lVar = (g7l) pair2.first;
                            dblVar = (dbl) pair2.second;
                            if (dblVar.c == g2lVar) {
                                Long l2 = (Long) map2.get(g7lVar.x());
                                wzk wzkVar5 = this.u;
                                W(wzkVar5);
                                g2l g2lVar4 = g2lVar;
                                String str3 = dblVar.a;
                                map3 = dblVar.b;
                                if (map3 == null) {
                                    map3 = Collections.EMPTY_MAP;
                                }
                                long jI1 = wzkVar5.i0(str, g7lVar, str3, map3, dblVar.c, l2);
                                if (g0().j0(null, z0l.Q0)) {
                                    int iU = g7lVar.u();
                                    l0();
                                    it3 = g7lVar.t().iterator();
                                    iU1 = 0;
                                    while (it3.hasNext()) {
                                        iU1 += ((k7l) it3.next()).U1();
                                    }
                                    T(iU, iU1, str, "sgtm_client");
                                }
                                g2lVar = g2lVar4;
                            }
                        }
                        wzk wzkVar6 = this.u;
                        W(wzkVar6);
                        listJ0 = wzkVar6.j0(str, yal.d(g2lVar), 1);
                        if (!listJ0.isEmpty()) {
                            j = ((wbl) listJ0.get(0)).g;
                            e().getClass();
                            if (System.currentTimeMillis() > ((Long) z0l.P.a(null)).longValue() + j) {
                                d().A.c(str, Long.valueOf(j), "[sgtm] client batches are queued too long. appId, creationTime");
                            }
                        }
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            int i4 = i2 + 1;
                            l = (Long) arrayList.get(i2);
                            wzkVar2 = this.u;
                            W(wzkVar2);
                            jLongValue = l.longValue();
                            wzkVar2.P();
                            wzkVar2.b0();
                            if (wzkVar2.S0().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                            }
                            continue;
                            i2 = i4;
                        }
                        wzk wzkVar7 = this.u;
                        W(wzkVar7);
                        wzkVar7.Q0();
                        wzk wzkVar8 = this.u;
                        W(wzkVar8);
                        wzkVar8.R0();
                        this.S = null;
                        W(u2lVar);
                        if (u2lVar.e0()) {
                            wzkVar = this.u;
                            W(wzkVar);
                            if (wzkVar.k0(str)) {
                                u(str);
                            } else {
                                W(u2lVar);
                                if (u2lVar.e0()) {
                                    this.T = -1L;
                                    O();
                                } else {
                                    this.T = -1L;
                                    O();
                                }
                            }
                        } else {
                            W(u2lVar);
                            if (u2lVar.e0()) {
                                this.T = -1L;
                                O();
                            } else {
                                this.T = -1L;
                                O();
                            }
                        }
                        this.H = 0L;
                        z3 = false;
                    }
                } else if (i3 == 204) {
                    i3 = 204;
                    if (iOException != null) {
                        h2l h2lVar2 = d().F;
                        numValueOf = Integer.valueOf(i3);
                        h2lVar2.c(numValueOf, Boolean.valueOf(z), "Network upload successful with code, uploadAttempted");
                        if (z) {
                            e3l e3lVar2 = this.A.z;
                            e().getClass();
                            e3lVar2.b(System.currentTimeMillis());
                        }
                        this.A.A.b(0L);
                        O();
                        if (z) {
                            d().F.c(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                        } else {
                            d().F.a("Purged empty bundles");
                        }
                        wzk wzkVar9 = this.u;
                        W(wzkVar9);
                        wzkVar9.P0();
                        map2 = new HashMap();
                        it = list.iterator();
                        while (true) {
                            zHasNext = it.hasNext();
                            g2lVar = g2l.w;
                            if (!zHasNext) {
                                break;
                                break;
                            }
                            Pair pair3 = (Pair) it.next();
                            g7lVar2 = (g7l) pair3.first;
                            dblVar2 = (dbl) pair3.second;
                            g2lVar2 = dblVar2.c;
                            g2lVar3 = dblVar2.c;
                            if (g2lVar2 != g2lVar) {
                                wzk wzkVar10 = this.u;
                                W(wzkVar10);
                                String str4 = dblVar2.a;
                                map4 = dblVar2.b;
                                if (map4 == null) {
                                    map4 = Collections.EMPTY_MAP;
                                }
                                long jI2 = wzkVar10.i0(str, g7lVar2, str4, map4, g2lVar3, null);
                                if (g2lVar3 != g2l.x) {
                                }
                            }
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair pair4 = (Pair) it2.next();
                            g7lVar = (g7l) pair4.first;
                            dblVar = (dbl) pair4.second;
                            if (dblVar.c == g2lVar) {
                                Long l3 = (Long) map2.get(g7lVar.x());
                                wzk wzkVar11 = this.u;
                                W(wzkVar11);
                                g2l g2lVar5 = g2lVar;
                                String str5 = dblVar.a;
                                map3 = dblVar.b;
                                if (map3 == null) {
                                    map3 = Collections.EMPTY_MAP;
                                }
                                long jI3 = wzkVar11.i0(str, g7lVar, str5, map3, dblVar.c, l3);
                                if (g0().j0(null, z0l.Q0)) {
                                    int iU2 = g7lVar.u();
                                    l0();
                                    it3 = g7lVar.t().iterator();
                                    iU1 = 0;
                                    while (it3.hasNext()) {
                                        iU1 += ((k7l) it3.next()).U1();
                                    }
                                    T(iU2, iU1, str, "sgtm_client");
                                }
                                g2lVar = g2lVar5;
                            }
                        }
                        wzk wzkVar12 = this.u;
                        W(wzkVar12);
                        listJ0 = wzkVar12.j0(str, yal.d(g2lVar), 1);
                        if (!listJ0.isEmpty()) {
                            j = ((wbl) listJ0.get(0)).g;
                            e().getClass();
                            if (System.currentTimeMillis() > ((Long) z0l.P.a(null)).longValue() + j) {
                                d().A.c(str, Long.valueOf(j), "[sgtm] client batches are queued too long. appId, creationTime");
                            }
                        }
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            int i5 = i2 + 1;
                            l = (Long) arrayList.get(i2);
                            wzkVar2 = this.u;
                            W(wzkVar2);
                            jLongValue = l.longValue();
                            wzkVar2.P();
                            wzkVar2.b0();
                            if (wzkVar2.S0().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                            }
                            continue;
                            i2 = i5;
                        }
                        wzk wzkVar13 = this.u;
                        W(wzkVar13);
                        wzkVar13.Q0();
                        wzk wzkVar14 = this.u;
                        W(wzkVar14);
                        wzkVar14.R0();
                        this.S = null;
                        W(u2lVar);
                        if (u2lVar.e0()) {
                            wzkVar = this.u;
                            W(wzkVar);
                            if (wzkVar.k0(str)) {
                                u(str);
                            } else {
                                W(u2lVar);
                                if (u2lVar.e0()) {
                                    this.T = -1L;
                                    O();
                                } else {
                                    this.T = -1L;
                                    O();
                                }
                            }
                        } else {
                            W(u2lVar);
                            if (u2lVar.e0()) {
                                this.T = -1L;
                                O();
                            } else {
                                this.T = -1L;
                                O();
                            }
                        }
                        this.H = 0L;
                        z3 = false;
                    }
                }
                String str6 = new String(bArr2, StandardCharsets.UTF_8);
                d().C.d("Network upload failed. Will retry later. code, error", Integer.valueOf(i3), iOException, str6.substring(0, Math.min(32, str6.length())));
                e3l e3lVar3 = this.A.A;
                e().getClass();
                e3lVar3.b(System.currentTimeMillis());
                if (i3 == 503 || i3 == 429) {
                    e3l e3lVar4 = this.A.y;
                    e().getClass();
                    e3lVar4.b(System.currentTimeMillis());
                }
                wzk wzkVar15 = this.u;
                W(wzkVar15);
                wzkVar15.o0(arrayList);
                O();
                z3 = false;
            } else {
                h2l h2lVar3 = d().F;
                numValueOf = Integer.valueOf(i3);
                h2lVar3.c(numValueOf, Boolean.valueOf(z), "Network upload successful with code, uploadAttempted");
                if (z) {
                    try {
                        e3l e3lVar5 = this.A.z;
                        e().getClass();
                        e3lVar5.b(System.currentTimeMillis());
                    } catch (SQLiteException e) {
                        d().x.b("Database error while trying to delete uploaded bundles", e);
                        e().getClass();
                        this.H = SystemClock.elapsedRealtime();
                        d().F.b("Disable upload, time", Long.valueOf(this.H));
                    }
                }
                this.A.A.b(0L);
                O();
                if (z) {
                    d().F.c(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                } else {
                    d().F.a("Purged empty bundles");
                }
                wzk wzkVar16 = this.u;
                W(wzkVar16);
                wzkVar16.P0();
                try {
                    map2 = new HashMap();
                    it = list.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        g2lVar = g2l.w;
                        if (!zHasNext) {
                            break;
                        }
                        Pair pair5 = (Pair) it.next();
                        g7lVar2 = (g7l) pair5.first;
                        dblVar2 = (dbl) pair5.second;
                        g2lVar2 = dblVar2.c;
                        g2lVar3 = dblVar2.c;
                        if (g2lVar2 != g2lVar) {
                            wzk wzkVar17 = this.u;
                            W(wzkVar17);
                            String str7 = dblVar2.a;
                            map4 = dblVar2.b;
                            if (map4 == null) {
                                map4 = Collections.EMPTY_MAP;
                            }
                            long jI4 = wzkVar17.i0(str, g7lVar2, str7, map4, g2lVar3, null);
                            if (g2lVar3 != g2l.x && jI4 != -1 && !g7lVar2.x().isEmpty()) {
                                map2.put(g7lVar2.x(), Long.valueOf(jI4));
                            }
                        }
                    }
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        Pair pair6 = (Pair) it2.next();
                        g7lVar = (g7l) pair6.first;
                        dblVar = (dbl) pair6.second;
                        if (dblVar.c == g2lVar) {
                            Long l4 = (Long) map2.get(g7lVar.x());
                            wzk wzkVar18 = this.u;
                            W(wzkVar18);
                            g2l g2lVar6 = g2lVar;
                            String str8 = dblVar.a;
                            map3 = dblVar.b;
                            if (map3 == null) {
                                map3 = Collections.EMPTY_MAP;
                            }
                            long jI5 = wzkVar18.i0(str, g7lVar, str8, map3, dblVar.c, l4);
                            if (g0().j0(null, z0l.Q0) && g0().j0(null, z0l.a1) && jI5 != -1) {
                                int iU3 = g7lVar.u();
                                l0();
                                it3 = g7lVar.t().iterator();
                                iU1 = 0;
                                while (it3.hasNext()) {
                                    iU1 += ((k7l) it3.next()).U1();
                                }
                                T(iU3, iU1, str, "sgtm_client");
                            }
                            g2lVar = g2lVar6;
                        }
                    }
                    wzk wzkVar19 = this.u;
                    W(wzkVar19);
                    listJ0 = wzkVar19.j0(str, yal.d(g2lVar), 1);
                    if (!listJ0.isEmpty()) {
                        j = ((wbl) listJ0.get(0)).g;
                        e().getClass();
                        if (System.currentTimeMillis() > ((Long) z0l.P.a(null)).longValue() + j) {
                            d().A.c(str, Long.valueOf(j), "[sgtm] client batches are queued too long. appId, creationTime");
                        }
                    }
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        int i6 = i2 + 1;
                        l = (Long) arrayList.get(i2);
                        try {
                            wzkVar2 = this.u;
                            W(wzkVar2);
                            jLongValue = l.longValue();
                            wzkVar2.P();
                            wzkVar2.b0();
                            try {
                                if (wzkVar2.S0().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                    throw new SQLiteException("Deleted fewer rows from queue than expected");
                                }
                                continue;
                                i2 = i6;
                            } catch (SQLiteException e2) {
                                k2l k2lVar = ((f4l) wzkVar2.q).x;
                                f4l.m(k2lVar);
                                k2lVar.x.b("Failed to delete a bundle in a queue table", e2);
                                throw e2;
                            }
                        } catch (SQLiteException e3) {
                            ArrayList arrayList2 = this.S;
                            if (arrayList2 == null || !arrayList2.contains(l)) {
                                throw e3;
                            }
                        }
                    }
                    wzk wzkVar110 = this.u;
                    W(wzkVar110);
                    wzkVar110.Q0();
                    wzk wzkVar111 = this.u;
                    W(wzkVar111);
                    wzkVar111.R0();
                    this.S = null;
                    W(u2lVar);
                    if (u2lVar.e0()) {
                        wzkVar = this.u;
                        W(wzkVar);
                        if (wzkVar.k0(str)) {
                            u(str);
                        } else {
                            W(u2lVar);
                            if (u2lVar.e0() || !N()) {
                                this.T = -1L;
                                O();
                            } else {
                                r();
                            }
                        }
                    } else {
                        W(u2lVar);
                        if (u2lVar.e0()) {
                            this.T = -1L;
                            O();
                        } else {
                            this.T = -1L;
                            O();
                        }
                    }
                    this.H = 0L;
                    z3 = false;
                } catch (Throwable th2) {
                    wzk wzkVar20 = this.u;
                    W(wzkVar20);
                    wzkVar20.R0();
                    throw th2;
                }
            }
            this.N = z3;
            P();
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
            this.N = z2;
            P();
            throw th;
        }
    }

    public final void z(f0l f0lVar) {
        ve0 ve0Var;
        ve0 ve0Var2;
        g().P();
        if (TextUtils.isEmpty(f0lVar.K())) {
            String strH = f0lVar.H();
            ual.p(strH);
            A(strH, 204, null, null, null);
            return;
        }
        String strH2 = f0lVar.H();
        ual.p(strH2);
        d().F.b("Fetching remote configuration", strH2);
        c4l c4lVar = this.q;
        W(c4lVar);
        s4l s4lVarL0 = c4lVar.l0(strH2);
        W(c4lVar);
        c4lVar.P();
        String str = (String) c4lVar.F.get(strH2);
        if (s4lVarL0 != null) {
            if (TextUtils.isEmpty(str)) {
                ve0Var2 = null;
            } else {
                ve0Var2 = new ve0(0);
                ve0Var2.put("If-Modified-Since", str);
            }
            W(c4lVar);
            c4lVar.P();
            String str2 = (String) c4lVar.G.get(strH2);
            if (!TextUtils.isEmpty(str2)) {
                if (ve0Var2 == null) {
                    ve0Var2 = new ve0(0);
                }
                ve0Var2.put("If-None-Match", str2);
            }
            ve0Var = ve0Var2;
        } else {
            ve0Var = null;
        }
        this.M = true;
        u2l u2lVar = this.t;
        W(u2lVar);
        i0l i0lVar = new i0l(this);
        f4l f4lVar = (f4l) u2lVar.q;
        u2lVar.P();
        u2lVar.b0();
        ebl eblVar = u2lVar.t.B;
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) z0l.f.a(null)).encodedAuthority((String) z0l.g.a(null)).path("config/app/".concat(String.valueOf(f0lVar.K()))).appendQueryParameter("platform", "android");
        ((f4l) eblVar.q).v.f0();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(192000L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.m0(new s2l(u2lVar, f0lVar.H(), url, (byte[]) null, ve0Var, i0lVar));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.c(k2l.d0(f0lVar.H()), string, "Failed to parse config URL. Not fetching. appId");
        }
    }
}
