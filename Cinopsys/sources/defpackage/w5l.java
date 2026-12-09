package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class w5l extends qtk implements f1l {
    public final sbl f;
    public Boolean g;
    public String h;

    public w5l(sbl sblVar) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        ual.p(sblVar);
        this.f = sblVar;
        this.h = null;
    }

    @Override // defpackage.f1l
    public final void A(vel velVar) {
        ual.m(velVar.q);
        ual.p(velVar.K);
        f(new h4l(this, velVar, (byte) 7));
    }

    @Override // defpackage.f1l
    public final void D(vel velVar) {
        g(velVar);
        I(new h4l(this, velVar, (byte) 1));
    }

    @Override // defpackage.f1l
    public final void E(vel velVar) {
        g(velVar);
        I(new h4l(this, velVar, (byte) 3));
    }

    @Override // defpackage.f1l
    public final void F(vel velVar) {
        ual.m(velVar.q);
        ual.p(velVar.K);
        f(new h4l(this, velVar, (byte) 6));
    }

    @Override // defpackage.f1l
    public final byte[] G(String str, itk itkVar) {
        ual.m(str);
        ual.p(itkVar);
        H(str, true);
        sbl sblVar = this.f;
        h2l h2lVar = sblVar.d().E;
        f4l f4lVar = sblVar.E;
        r1l r1lVar = f4lVar.B;
        String str2 = itkVar.q;
        h2lVar.b("Log and bundle. event", r1lVar.a(str2));
        sblVar.e().getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) sblVar.g().i0(new nr9(this, itkVar, str)).get();
            if (bArr == null) {
                sblVar.d().x.b("Log and bundle returned null. appId", k2l.d0(str));
                bArr = new byte[0];
            }
            sblVar.e().getClass();
            sblVar.d().E.d("Log and bundle processed. event, size, time_ms", f4lVar.B.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            sblVar.d().x.d("Failed to log and bundle. appId, event, error", k2l.d0(str), f4lVar.B.a(str2), e);
            return null;
        }
    }

    public final void H(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        sbl sblVar = this.f;
        if (zIsEmpty) {
            sblVar.d().x.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                Boolean boolValueOf = this.g;
                if (boolValueOf == null) {
                    boolean z2 = true;
                    if (!"com.google.android.gms".equals(this.h) && !sqh.x(sblVar.E.q, Binder.getCallingUid()) && !x46.a(sblVar.E.q).b(Binder.getCallingUid())) {
                        z2 = false;
                    }
                    boolValueOf = Boolean.valueOf(z2);
                    this.g = boolValueOf;
                }
                if (boolValueOf.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                sblVar.d().x.b("Measurement Service called with invalid calling package. appId", k2l.d0(str));
                throw e;
            }
        }
        if (this.h == null) {
            Context context = sblVar.E.q;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = m46.a;
            if (sqh.M(callingUid, context, str)) {
                this.h = str;
            }
        }
        if (str.equals(this.h)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void I(Runnable runnable) {
        sbl sblVar = this.f;
        if (sblVar.g().g0()) {
            runnable.run();
        } else {
            sblVar.g().j0(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v28, types: [java.util.ArrayList] */
    @Override // defpackage.qtk
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        ?? arrayList;
        List list;
        sbl sblVar = this.f;
        ArrayList arrayList2 = null;
        h1l h1lVar = null;
        n1l k1lVar = null;
        boolean z = false;
        switch (i) {
            case 1:
                itk itkVar = (itk) stk.a(parcel, itk.CREATOR);
                vel velVar = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                t(itkVar, velVar);
                parcel2.writeNoException();
                return true;
            case 2:
                acl aclVar = (acl) stk.a(parcel, acl.CREATOR);
                vel velVar2 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                k(aclVar, velVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                vel velVar3 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                m(velVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                itk itkVar2 = (itk) stk.a(parcel, itk.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                stk.d(parcel);
                ual.p(itkVar2);
                ual.m(string);
                H(string, true);
                I(new y9d(this, itkVar2, string, (byte) 8));
                parcel2.writeNoException();
                return true;
            case 6:
                vel velVar4 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                E(velVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                vel velVar5 = (vel) stk.a(parcel, vel.CREATOR);
                z = parcel.readInt() != 0;
                stk.d(parcel);
                g(velVar5);
                String str = velVar5.q;
                ual.p(str);
                try {
                    List<ccl> list2 = (List) sblVar.g().h0(new nsk(this, (Object) str, (byte) 2)).get();
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    for (ccl cclVar : list2) {
                        if (z || !gcl.G0(cclVar.c)) {
                            arrayList3.add(new acl(cclVar));
                        }
                        break;
                    }
                    arrayList2 = arrayList3;
                } catch (InterruptedException | ExecutionException e) {
                    sblVar.d().x.c(k2l.d0(str), e, "Failed to get user properties. appId");
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList2);
                return true;
            case 9:
                itk itkVar3 = (itk) stk.a(parcel, itk.CREATOR);
                String string2 = parcel.readString();
                stk.d(parcel);
                byte[] bArrG = G(string2, itkVar3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrG);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                stk.d(parcel);
                p(j, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                vel velVar6 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                String strW = w(velVar6);
                parcel2.writeNoException();
                parcel2.writeString(strW);
                return true;
            case 12:
                dpk dpkVar = (dpk) stk.a(parcel, dpk.CREATOR);
                vel velVar7 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                l(dpkVar, velVar7);
                parcel2.writeNoException();
                return true;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                dpk dpkVar2 = (dpk) stk.a(parcel, dpk.CREATOR);
                stk.d(parcel);
                ual.p(dpkVar2);
                ual.p(dpkVar2.u);
                ual.m(dpkVar2.q);
                H(dpkVar2.q, true);
                I(new zwk(this, new dpk(dpkVar2), z, (byte) 18));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                ClassLoader classLoader = stk.a;
                z = parcel.readInt() != 0;
                vel velVar8 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                List listX = x(string6, string7, z, velVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listX);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                ClassLoader classLoader2 = stk.a;
                z = parcel.readInt() != 0;
                stk.d(parcel);
                H(string8, true);
                try {
                    List<ccl> list3 = (List) sblVar.g().h0(new p4l(this, string8, string9, string10, (byte) 1)).get();
                    arrayList = new ArrayList(list3.size());
                    for (ccl cclVar2 : list3) {
                        if (z || !gcl.G0(cclVar2.c)) {
                            arrayList.add(new acl(cclVar2));
                        }
                        break;
                    }
                } catch (InterruptedException | ExecutionException e2) {
                    sblVar.d().x.c(k2l.d0(string8), e2, "Failed to get user properties as. appId");
                    arrayList = Collections.EMPTY_LIST;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                vel velVar9 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                List listR = r(string11, string12, velVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                stk.d(parcel);
                H(string13, true);
                try {
                    list = (List) sblVar.g().h0(new p4l(this, string13, string14, string15, (byte) 3)).get();
                    break;
                } catch (InterruptedException | ExecutionException e3) {
                    sblVar.d().x.b("Failed to get conditional user properties as", e3);
                    list = Collections.EMPTY_LIST;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(list);
                return true;
            case 18:
                vel velVar10 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                u(velVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) stk.a(parcel, Bundle.CREATOR);
                vel velVar11 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                h(bundle, velVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                vel velVar12 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                v(velVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                vel velVar13 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                ask askVarI = i(velVar13);
                parcel2.writeNoException();
                if (askVarI == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                askVarI.writeToParcel(parcel2, 1);
                return true;
            case 24:
                vel velVar14 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                g(velVar14);
                ual.p(velVar14.q);
                List list4 = Collections.EMPTY_LIST;
                parcel2.writeNoException();
                parcel2.writeTypedList(list4);
                return true;
            case 25:
                vel velVar15 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                A(velVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                vel velVar16 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                F(velVar16);
                parcel2.writeNoException();
                return true;
            case 27:
                vel velVar17 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                s(velVar17);
                parcel2.writeNoException();
                return true;
            case 29:
                vel velVar18 = (vel) stk.a(parcel, vel.CREATOR);
                yal yalVar = (yal) stk.a(parcel, yal.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    k1lVar = iInterfaceQueryLocalInterface instanceof n1l ? (n1l) iInterfaceQueryLocalInterface : new k1l(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback", (byte) 1);
                }
                stk.d(parcel);
                o(velVar18, yalVar, k1lVar);
                parcel2.writeNoException();
                return true;
            case 30:
                vel velVar19 = (vel) stk.a(parcel, vel.CREATOR);
                vnk vnkVar = (vnk) stk.a(parcel, vnk.CREATOR);
                stk.d(parcel);
                n(velVar19, vnkVar);
                parcel2.writeNoException();
                return true;
            case 31:
                vel velVar20 = (vel) stk.a(parcel, vel.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    h1lVar = iInterfaceQueryLocalInterface2 instanceof h1l ? (h1l) iInterfaceQueryLocalInterface2 : new h1l(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback", (byte) 1);
                }
                stk.d(parcel);
                g(velVar20);
                String str2 = velVar20.q;
                ual.p(str2);
                sblVar.g().j0(new y9d(this, h1lVar, str2));
                parcel2.writeNoException();
                return true;
            case 32:
                vel velVar21 = (vel) stk.a(parcel, vel.CREATOR);
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(msk.CREATOR);
                stk.d(parcel);
                z(velVar21, arrayListCreateTypedArrayList);
                parcel2.writeNoException();
                return true;
            case 33:
                vel velVar22 = (vel) stk.a(parcel, vel.CREATOR);
                stk.d(parcel);
                D(velVar22);
                parcel2.writeNoException();
                return true;
        }
    }

    public final void f(Runnable runnable) {
        sbl sblVar = this.f;
        if (sblVar.g().g0()) {
            runnable.run();
        } else {
            sblVar.g().l0(runnable);
        }
    }

    public final void g(vel velVar) {
        ual.p(velVar);
        String str = velVar.q;
        ual.m(str);
        H(str, false);
        this.f.m0().i0(velVar.t);
    }

    @Override // defpackage.f1l
    public final void h(Bundle bundle, vel velVar) {
        g(velVar);
        String str = velVar.q;
        ual.p(str);
        I(new n02(this, bundle, str, velVar, false, (byte) 4));
    }

    @Override // defpackage.f1l
    public final ask i(vel velVar) {
        g(velVar);
        String str = velVar.q;
        ual.m(str);
        sbl sblVar = this.f;
        try {
            return (ask) sblVar.g().i0(new nsk(this, (Object) velVar, (byte) 1)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            sblVar.d().x.c(k2l.d0(str), e, "Failed to get consent. appId");
            return new ask(null);
        }
    }

    @Override // defpackage.f1l
    public final void k(acl aclVar, vel velVar) {
        ual.p(aclVar);
        g(velVar);
        I(new y9d(this, aclVar, velVar, (byte) 9));
    }

    @Override // defpackage.f1l
    public final void l(dpk dpkVar, vel velVar) {
        ual.p(dpkVar);
        ual.p(dpkVar.u);
        g(velVar);
        dpk dpkVar2 = new dpk(dpkVar);
        dpkVar2.q = velVar.q;
        I(new y9d(this, dpkVar2, velVar, (byte) 6));
    }

    @Override // defpackage.f1l
    public final void m(vel velVar) {
        g(velVar);
        I(new h4l(this, velVar, (byte) 5));
    }

    @Override // defpackage.f1l
    public final void n(vel velVar, vnk vnkVar) {
        g(velVar);
        I(new y9d(this, velVar, vnkVar, false, (byte) 11));
    }

    @Override // defpackage.f1l
    public final void o(vel velVar, yal yalVar, n1l n1lVar) {
        g(velVar);
        String str = velVar.q;
        ual.p(str);
        this.f.g().j0(new n02(this, str, yalVar, n1lVar, false, (byte) 3));
    }

    @Override // defpackage.f1l
    public final void p(long j, String str, String str2, String str3) {
        I(new k4l(this, str2, str3, str, j));
    }

    @Override // defpackage.f1l
    public final List r(String str, String str2, vel velVar) {
        g(velVar);
        String str3 = velVar.q;
        ual.p(str3);
        sbl sblVar = this.f;
        try {
            return (List) sblVar.g().h0(new p4l(this, str3, str, str2, (byte) 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            sblVar.d().x.b("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.f1l
    public final void s(vel velVar) {
        g(velVar);
        I(new h4l(this, velVar, (byte) 0));
    }

    @Override // defpackage.f1l
    public final void t(itk itkVar, vel velVar) {
        ual.p(itkVar);
        g(velVar);
        I(new y9d(this, itkVar, velVar, (byte) 7));
    }

    @Override // defpackage.f1l
    public final void u(vel velVar) {
        String str = velVar.q;
        ual.m(str);
        H(str, false);
        I(new h4l(this, velVar, (byte) 2));
    }

    @Override // defpackage.f1l
    public final void v(vel velVar) {
        ual.m(velVar.q);
        ual.p(velVar.K);
        f(new h4l(this, velVar, (byte) 4));
    }

    @Override // defpackage.f1l
    public final String w(vel velVar) {
        g(velVar);
        sbl sblVar = this.f;
        try {
            return (String) sblVar.g().h0(new nsk(sblVar, velVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            sblVar.d().x.c(k2l.d0(velVar.q), e, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // defpackage.f1l
    public final List x(String str, String str2, boolean z, vel velVar) {
        g(velVar);
        String str3 = velVar.q;
        ual.p(str3);
        sbl sblVar = this.f;
        try {
            List<ccl> list = (List) sblVar.g().h0(new p4l(this, str3, str, str2, (byte) 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (ccl cclVar : list) {
                if (z || !gcl.G0(cclVar.c)) {
                    arrayList.add(new acl(cclVar));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            sblVar.d().x.c(k2l.d0(str3), e, "Failed to query user properties. appId");
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.f1l
    public final void z(vel velVar, List list) {
        g(velVar);
        I(new y9d(this, velVar, list, false, (byte) 12));
    }
}
