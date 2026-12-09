package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class vyk extends d5l {
    public final /* synthetic */ byte t = 1;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public vyk(fwk fwkVar, IBinder iBinder) {
        this.u = iBinder;
        this.v = fwkVar;
    }

    @Override // defpackage.d5l
    public final void a() {
        HashMap map;
        wyk iwkVar = null;
        int i = 0;
        switch (this.t) {
            case 0:
                try {
                    u3l u3lVar = (u3l) this.v;
                    wyk wykVar = u3lVar.a.m;
                    String str = u3lVar.b;
                    Bundle bundle = new Bundle();
                    HashMap map2 = h5l.a;
                    synchronized (h5l.class) {
                        map = h5l.a;
                        map.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
                    if (map.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
                    }
                    if (map.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
                    }
                    y1l y1lVar = new y1l((u3l) this.v, (jyg) this.u);
                    iwk iwkVar2 = (iwk) wykVar;
                    iwkVar2.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    parcelObtain.writeString(str);
                    int i2 = guk.a;
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(y1lVar);
                    try {
                        iwkVar2.f.transact(2, parcelObtain, null, 1);
                        return;
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e) {
                    u3l u3lVar2 = (u3l) this.v;
                    m37 m37Var = u3l.c;
                    Object[] objArr = {u3lVar2.b};
                    m37Var.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", m37.c(m37Var.a, "error requesting in-app review for %s", objArr), e);
                    }
                    ((jyg) this.u).a(new RuntimeException(e));
                    return;
                }
            default:
                yel yelVar = (yel) ((fwk) this.v).t;
                IBinder iBinder = (IBinder) this.u;
                int i3 = pxk.g;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    iwkVar = iInterfaceQueryLocalInterface instanceof wyk ? (wyk) iInterfaceQueryLocalInterface : new iwk(iBinder);
                }
                yelVar.m = iwkVar;
                m37 m37Var2 = yelVar.b;
                m37Var2.a("linkToDeath", new Object[0]);
                try {
                    yelVar.m.asBinder().linkToDeath(yelVar.j, 0);
                    break;
                } catch (RemoteException e2) {
                    Object[] objArr2 = new Object[0];
                    m37Var2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", m37.c(m37Var2.a, "linkToDeath failed", objArr2), e2);
                    }
                }
                yelVar.g = false;
                ArrayList arrayList = yelVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                yelVar.d.clear();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyk(u3l u3lVar, jyg jygVar, jyg jygVar2) {
        super(jygVar);
        this.u = jygVar2;
        this.v = u3lVar;
    }
}
