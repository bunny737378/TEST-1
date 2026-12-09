package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.io.IOException;
import java.io.Serializable;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class vmb implements xzc, sj9, sl5, k30, y8l, ecl, c3d {
    public final /* synthetic */ byte q;
    public final Object t;

    public vmb(byte b) {
        this.q = b;
        switch (b) {
            case 18:
                this.t = new EnumMap(kzk.class);
                break;
            default:
                this.t = new LinkedHashMap();
                break;
        }
    }

    public static vmb r(Object obj) {
        if (obj == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        byte b = 8;
        if (i >= 37) {
            return new vmb(new gzg(obj), b);
        }
        if (i >= 33) {
            return new vmb(new fzg(obj), b);
        }
        return null;
    }

    @Override // defpackage.xzc
    public final void F(ujc ujcVar) {
        ujcVar.getClass();
        pq6 pq6Var = (pq6) this.t;
        if (pq6Var != null) {
            ((pn6) pq6Var.u).j(ujcVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    @Override // defpackage.y8l
    public final void a(int i, IOException iOException, byte[] bArr) {
        k2l k2lVar;
        int i2 = i;
        fsk fskVar = (fsk) this.t;
        if (i2 == 200 || i2 == 204) {
            if (iOException == null) {
                f4l f4lVar = (f4l) fskVar.q;
                h3l h3lVar = f4lVar.w;
                zrk zrkVar = f4lVar.v;
                k2lVar = f4lVar.x;
                gcl gclVar = f4lVar.A;
                f4l.k(h3lVar);
                h3lVar.J.a(true);
                if (bArr != null || bArr.length == 0) {
                    f4l.m(k2lVar);
                    k2lVar.E.a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        f4l.m(k2lVar);
                        k2lVar.E.a("Deferred Deep Link is empty.");
                        return;
                    }
                    String strOptString2 = jSONObject.optString("gclid", "");
                    String strOptString3 = jSONObject.optString("gbraid", "");
                    String strOptString4 = jSONObject.optString("gad_source", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    Bundle bundle = new Bundle();
                    f4l.k(gclVar);
                    if (!gclVar.Y0(strOptString)) {
                        f4l.m(k2lVar);
                        k2lVar.A.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                        kqk.a();
                        if (zrkVar.j0(null, z0l.E0) && gcl.x0(f4lVar.q().f0())) {
                            gclVar.f1(bundle, Uri.parse(strOptString), false);
                            bundle.putString("_cis", "ddp");
                            u8l u8lVar = f4lVar.E;
                            f4l.l(u8lVar);
                            u8lVar.k0("auto", "_cmp", bundle);
                            return;
                        }
                        return;
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        bundle.putString("gbraid", strOptString3);
                    }
                    if (!TextUtils.isEmpty(strOptString4)) {
                        bundle.putString("gad_source", strOptString4);
                    }
                    bundle.putString("gclid", strOptString2);
                    bundle.putString("_cis", "ddp");
                    kqk.a();
                    if (zrkVar.j0(null, z0l.E0) && gcl.x0(f4lVar.q().f0())) {
                        gclVar.f1(bundle, Uri.parse(strOptString), true);
                    }
                    u8l u8lVar2 = f4lVar.E;
                    f4l.l(u8lVar2);
                    u8lVar2.k0("auto", "_cmp", bundle);
                    gclVar.Z0(strOptString, dOptDouble);
                    return;
                } catch (JSONException e) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.b("Failed to parse the Deferred Deep Link response. exception", e);
                    return;
                }
            }
        } else if (i2 == 304) {
            i2 = 304;
            if (iOException == null) {
                f4l f4lVar2 = (f4l) fskVar.q;
                h3l h3lVar2 = f4lVar2.w;
                zrk zrkVar2 = f4lVar2.v;
                k2lVar = f4lVar2.x;
                gcl gclVar2 = f4lVar2.A;
                f4l.k(h3lVar2);
                h3lVar2.J.a(true);
                if (bArr != null) {
                }
                f4l.m(k2lVar);
                k2lVar.E.a("Deferred Deep Link response empty.");
                return;
            }
        }
        k2l k2lVar3 = ((f4l) fskVar.q).x;
        f4l.m(k2lVar3);
        k2lVar3.A.c(Integer.valueOf(i2), iOException, "Network Request for Deferred Deep Link failed. response, exception");
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        jfl jflVar = new jfl((jyg) obj2, (byte) 1);
        d0l d0lVar = (d0l) ((azk) obj).u();
        scd scdVar = (scd) this.t;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        int i = kuk.a;
        parcelObtain.writeStrongBinder(jflVar);
        parcelObtain.writeInt(1);
        scdVar.writeToParcel(parcelObtain, 0);
        d0lVar.a(parcelObtain, 12);
    }

    @Override // defpackage.sj9
    public final boolean b(uj9 uj9Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.ecl
    public final void c(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        sbl sblVar = (sbl) this.t;
        if (!zIsEmpty) {
            sblVar.g().j0(new n02(this, str, str2, bundle, (byte) 10));
            return;
        }
        f4l f4lVar = sblVar.E;
        if (f4lVar != null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("AppId not known when logging event", str2);
        }
    }

    @Override // defpackage.sl5
    public final boolean d() {
        return ((e2a) this.t).d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sl5
    public final Serializable e(int i, la3 la3Var) {
        zsh zshVar;
        if (la3Var instanceof zsh) {
            zshVar = (zsh) la3Var;
            int i2 = zshVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zshVar.x = i2 - Integer.MIN_VALUE;
            } else {
                zshVar = new zsh(this, la3Var);
            }
        } else {
            zshVar = new zsh(this, la3Var);
        }
        Object objB = zshVar.v;
        int i3 = zshVar.x;
        if (i3 == 0) {
            d26.N(objB);
            e2a e2aVar = (e2a) this.t;
            zshVar.x = 1;
            objB = e2aVar.b(i, zshVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objB).iterator();
        while (it.hasNext()) {
            eg egVarD = dq4.D((bs5) it.next());
            if (egVarD != null) {
                arrayList.add(egVarD);
            }
        }
        return arrayList;
    }

    @Override // defpackage.sl5
    public final boolean f() {
        return ((e2a) this.t).c;
    }

    @Override // defpackage.sj9
    public final void g(uj9 uj9Var) {
        Toolbar toolbar = (Toolbar) this.t;
        ge geVar = toolbar.q.L;
        if (geVar == null || !geVar.j()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.b0.u).iterator();
            while (it.hasNext()) {
                ((qq5) it.next()).a.s();
            }
        }
    }

    @Override // defpackage.k30
    public final fg5 get(int i) {
        return ((og5[]) this.t)[i];
    }

    @Override // defpackage.sl5
    public final boolean h() {
        return ((e2a) this.t).a();
    }

    public final dsa i() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 4:
                return ((xk7) obj).t;
            default:
                return ((wn7) obj).r;
        }
    }

    public final boolean j() {
        switch (this.q) {
            case 4:
                ((xk7) this.t).getClass();
                break;
            default:
                ((wn7) this.t).getClass();
                break;
        }
        return false;
    }

    public final rpd k(nl2 nl2Var) {
        switch (this.q) {
            case 4:
                break;
        }
        return ck7.F(this, nl2Var);
    }

    public final long l() {
        switch (this.q) {
            case 4:
                return ((xk7) this.t).i();
            default:
                return ((wn7) this.t).i();
        }
    }

    @Override // defpackage.xzc
    public final void m(pl3 pl3Var) {
        pl3Var.getClass();
        pq6 pq6Var = (pq6) this.t;
        if (pq6Var != null) {
            ((pn6) pq6Var.t).j(pl3Var);
        }
    }

    public final ArrayList n() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 4:
                List list = ((xk7) obj).p;
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new c9d((yk7) it.next()));
                }
                return arrayList;
            default:
                wn7 wn7Var = (wn7) obj;
                List list2 = wn7Var.n;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new g9d((xn7) it2.next(), wn7Var.r));
                }
                return arrayList2;
        }
    }

    public final vmb o(vmb vmbVar) {
        int[] iArr = (int[]) this.t;
        int length = iArr.length;
        int[] iArr2 = (int[]) vmbVar.t;
        if (length - iArr2.length < 0) {
            return this;
        }
        int[] iArr3 = klc.a;
        int i = iArr[0];
        int[] iArr4 = klc.b;
        int i2 = iArr4[i] - iArr4[iArr2[0]];
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        int length2 = iArr2.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length2) {
            iArrCopyOf[i4] = iArrCopyOf[i4] ^ klc.a(klc.b[iArr2[i3]] + i2);
            i3++;
            i4++;
        }
        return new vmb(iArrCopyOf, 0).o(vmbVar);
    }

    public final URLConnection p() {
        return ((URL) this.t).openConnection();
    }

    public final void q(zbb zbbVar, ecb ecbVar) {
        ecbVar.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.t;
        linkedHashMap.remove(zbbVar);
        linkedHashMap.put(zbbVar, ecbVar);
        if (linkedHashMap.size() > 6) {
            Set setKeySet = linkedHashMap.keySet();
            setKeySet.getClass();
            linkedHashMap.remove(ql2.J0(setKeySet));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void s(kzk kzkVar, int i) {
        fzk fzkVar;
        if (i == -30) {
            fzkVar = fzk.TCF;
        } else if (i == -20) {
            fzkVar = fzk.API;
        } else if (i == -10) {
            fzkVar = fzk.MANIFEST;
        } else if (i != 0) {
            fzkVar = i != 30 ? fzk.UNSET : fzk.INITIALIZATION;
        } else {
            fzkVar = fzk.API;
        }
        ((EnumMap) this.t).put(kzkVar, fzkVar);
    }

    public final void t(kzk kzkVar, fzk fzkVar) {
        ((EnumMap) this.t).put(kzkVar, fzkVar);
    }

    public final String toString() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 9:
                return "TintColorFilterParams(colorProvider=" + ((ym2) obj) + "))";
            case 12:
                return ((URL) obj).toString();
            case 18:
                StringBuilder sb = new StringBuilder("1");
                for (kzk kzkVar : kzk.values()) {
                    fzk fzkVar = (fzk) ((EnumMap) obj).get(kzkVar);
                    if (fzkVar == null) {
                        fzkVar = fzk.UNSET;
                    }
                    sb.append(fzkVar.q);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vmb(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public /* synthetic */ vmb(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj2;
    }

    public vmb(EnumMap enumMap) {
        this.q = (byte) 18;
        EnumMap enumMap2 = new EnumMap(kzk.class);
        this.t = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public /* synthetic */ vmb(z8a z8aVar) {
        this.q = (byte) 2;
        this.t = (quk) z8aVar.t;
    }

    public vmb(int[] iArr, int i) {
        this.q = (byte) 0;
        iArr.getClass();
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            } else if (iArr[i2] != 0) {
                break;
            } else {
                i2++;
            }
        }
        i2 = i2 < 0 ? 0 : i2;
        int[] iArr2 = new int[(iArr.length - i2) + i];
        this.t = iArr2;
        ze0.y0(0, i2, iArr.length, iArr, iArr2);
    }

    public vmb(float f, float f2, j30 j30Var) {
        this.q = (byte) 14;
        int iB = j30Var.b();
        og5[] og5VarArr = new og5[iB];
        for (int i = 0; i < iB; i++) {
            og5VarArr[i] = new og5(f, f2, j30Var.a(i));
        }
        this.t = og5VarArr;
    }
}
