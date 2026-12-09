package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class iik implements vfg {
    public Object q;
    public Object t;

    public iik(ArrayList arrayList) {
        List list = Collections.EMPTY_LIST;
        this.q = new HashMap();
        this.t = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hfl hflVar = (hfl) it.next();
            if (TextUtils.isEmpty(hflVar.f())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                hfl hflVar2 = (hfl) ((HashMap) this.q).put(hflVar.f(), hflVar);
                if (hflVar2 != null) {
                    String canonicalName = hflVar2.getClass().getCanonicalName();
                    String canonicalName2 = hflVar.getClass().getCanonicalName();
                    ds.i(cg5.r(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                    throw null;
                }
            }
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            ((ArrayList) this.t).addAll(list);
        } else {
            it2.next().getClass();
            w46.o();
            throw null;
        }
    }

    public final t78 a() {
        return (t78) this.q;
    }

    public final void b(String str, String str2, Bundle bundle, long j) {
        try {
            ((ewk) this.q).j(str, str2, bundle, j);
        } catch (RemoteException e) {
            f4l f4lVar = ((AppMeasurementDynamiteService) this.t).f;
            if (f4lVar != null) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.b("Event interceptor threw exception", e);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.vfg
    public final Object get() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        qzk qzkVar = (qzk) this.q;
        String str = (String) this.t;
        int i = r76.a;
        int i2 = u2a.F;
        tb1 tb1Var = new tb1();
        tb1Var.d = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);
        long j8 = 0;
        tb1Var.a = 0L;
        tb1Var.b = 0L;
        tb1Var.c = 0;
        tb1 tb1VarC = tb1Var.c(str.getBytes());
        ByteBuffer byteBuffer = (ByteBuffer) tb1VarC.d;
        byteBuffer.put((byte) 0);
        if (byteBuffer.remaining() < 8) {
            tb1VarC.a();
        }
        tb1 tb1VarC2 = tb1VarC.c("".getBytes());
        tb1VarC2.a();
        ByteBuffer byteBuffer2 = (ByteBuffer) tb1VarC2.d;
        byteBuffer2.flip();
        if (byteBuffer2.remaining() > 0) {
            tb1VarC2.c = byteBuffer2.remaining() + tb1VarC2.c;
            switch (byteBuffer2.remaining()) {
                case 1:
                    j = 0;
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 2:
                    j2 = 0;
                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << 8);
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 3:
                    j3 = 0;
                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << 8);
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 4:
                    j4 = 0;
                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << 8);
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 5:
                    j5 = 0;
                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << 8);
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 6:
                    j6 = 0;
                    j5 = j6 ^ (((long) (byteBuffer2.get(5) & 255)) << 40);
                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << 8);
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 7:
                    j6 = ((long) (byteBuffer2.get(6) & 255)) << 48;
                    j5 = j6 ^ (((long) (byteBuffer2.get(5) & 255)) << 40);
                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << 8);
                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                    j8 = 0;
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 8:
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 9:
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 10:
                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 11:
                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 12:
                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 14:
                    j8 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 15:
                    j8 = ((long) (byteBuffer2.get(14) & 255)) << 48;
                    j8 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                    j7 = byteBuffer2.getLong();
                    tb1VarC2.a ^= Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L;
                    tb1VarC2.b ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
        long j9 = tb1VarC2.a;
        long j10 = tb1VarC2.c;
        long j11 = tb1VarC2.b ^ j10;
        long j12 = (j9 ^ j10) + j11;
        long j13 = j11 + j12;
        long j14 = (j12 ^ (j12 >>> 33)) * (-49064778989728563L);
        long j15 = (j14 ^ (j14 >>> 33)) * (-4265267296055464877L);
        long j16 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
        long j17 = (j16 ^ (j16 >>> 33)) * (-4265267296055464877L);
        long j18 = j17 ^ (j17 >>> 33);
        long j19 = (j15 ^ (j15 >>> 33)) + j18;
        tb1VarC2.a = j19;
        tb1VarC2.b = j18 + j19;
        byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(tb1VarC2.a).putLong(tb1VarC2.b).array();
        bArrArray.getClass();
        return ((hd1) qzkVar.t).a((byte[]) bArrArray.clone());
    }

    public iik(AppMeasurementSdk appMeasurementSdk, pe8 pe8Var) {
        this.t = pe8Var;
        appMeasurementSdk.a(new kwk(this));
        this.q = new HashSet();
    }

    public /* synthetic */ iik(Object obj, Object obj2) {
        this.t = obj;
        this.q = obj2;
    }
}
