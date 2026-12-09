package defpackage;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m12 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ m12(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() {
        xn7 xn7Var;
        boolean z;
        List listF1;
        Object[] objArr;
        Object[] objArr2;
        Object value;
        byte b = this.q;
        Object obj = null;
        ska skaVar = null;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                e1g e1gVar = (e1g) obj3;
                et5 et5Var = (et5) obj2;
                if (e1gVar != null) {
                    ((e04) e1gVar).a();
                }
                et5Var.b();
                return woiVar;
            case 1:
                s7g s7gVar = (s7g) obj3;
                String str = (String) obj2;
                s7gVar.getClass();
                wn7 wn7VarH = s7gVar.a.h();
                List list = wn7VarH.n;
                int i = wn7VarH.p;
                int i2 = wn7VarH.o;
                for (Object obj4 : list) {
                    if (((xn7) obj4).k.equals(str)) {
                        obj = obj4;
                        xn7Var = (xn7) obj;
                        if (xn7Var != null) {
                            int i3 = xn7Var.p;
                            z = ((Math.min(xn7Var.o + i3, i) - Math.max(xn7Var.o, i2)) << 1) >= Math.min(i3, i - i2);
                        }
                        return Boolean.valueOf(z);
                    }
                }
                xn7Var = (xn7) obj;
                if (xn7Var != null) {
                    int i4 = xn7Var.p;
                    if (((Math.min(xn7Var.o + i4, i) - Math.max(xn7Var.o, i2)) << 1) >= Math.min(i4, i - i2)) {
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                ((gt5) obj3).j((sm1) obj2);
                return woiVar;
            case 3:
                ((tj2) obj3).e((String) obj2);
                return woiVar;
            case 4:
                ((gt5) obj3).j(((euh) obj2).a);
                return woiVar;
            case 5:
                ((gt5) obj3).j(xcg.t1(((kb0) obj2).t, '-'));
                return woiVar;
            case 6:
                ((gt5) obj3).j((br2) obj2);
                return woiVar;
            case 7:
                ((ak) obj3).g.j(edg.w0(((mj4) obj2).b, ".gz", false) ? "cinopsys_backup_legacy.json.gz" : "cinopsys_backup_legacy.json");
                return woiVar;
            case 8:
                uu5 uu5Var = ((o13) obj3).q;
                zuf zufVar = uu5Var.c;
                yuf yufVarM = zufVar.m();
                int i5 = 0;
                while (true) {
                    try {
                        if (i5 < zufVar.t) {
                            if (yufVarM.l(i5)) {
                                Object objN = yufVarM.n(i5);
                                if (objN == obj2) {
                                    objArr2 = true;
                                } else {
                                    x2d x2dVar = objN instanceof x2d ? (x2d) objN : null;
                                    if ((x2dVar != null ? x2dVar.a() : null) != obj2) {
                                        objArr2 = false;
                                    } else {
                                        objArr2 = true;
                                    }
                                }
                                if (objArr2 != false) {
                                    ska skaVar2 = new ska(i5, null);
                                    yufVarM.c();
                                    skaVar = skaVar2;
                                }
                            }
                            int[] iArr = yufVarM.b;
                            int i6 = i5 + 1;
                            int iD = (i6 < yufVarM.c ? iArr[(i6 * 5) + 4] : yufVarM.e) - bvf.d(iArr, i5);
                            int i7 = 0;
                            while (true) {
                                if (i7 >= iD) {
                                    i5 = i6;
                                } else {
                                    Object objH = yufVarM.h(i5, i7);
                                    if (objH == obj2) {
                                        objArr = true;
                                    } else {
                                        x2d x2dVar2 = objH instanceof x2d ? (x2d) objH : null;
                                        if ((x2dVar2 != null ? x2dVar2.a() : null) != obj2) {
                                            objArr = false;
                                        } else {
                                            objArr = true;
                                        }
                                    }
                                    if (objArr == true) {
                                        skaVar = new ska(i5, Integer.valueOf(i7));
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                        }
                        yufVarM.c();
                    } catch (Throwable th) {
                        yufVarM.c();
                        throw th;
                    }
                }
                if (skaVar != null) {
                    int i8 = skaVar.a;
                    Integer num = skaVar.b;
                    yuf yufVarM2 = zufVar.m();
                    try {
                        ArrayList arrayListJ0 = sy1.j0(yufVarM2, i8, num);
                        yufVarM2.c();
                        listF1 = ql2.f1(arrayListJ0, uu5Var.M());
                    } catch (Throwable th2) {
                        yufVarM2.c();
                        throw th2;
                    }
                } else {
                    listF1 = mp4.q;
                }
                return new r03(listF1, uu5Var.D);
            case 9:
                ((gt5) obj3).j(((hf0) obj2).b);
                return woiVar;
            case 10:
                ((wd3) obj3).g((j31) obj2);
                return woiVar;
            case 11:
                ((vl3) obj3).j(new ql3(new zbd((ujc) obj2)));
                return woiVar;
            case 12:
                vl3 vl3Var = (vl3) obj3;
                bng bngVar = (bng) obj2;
                if (vl3Var != null) {
                    vl3Var.j(new ql3(new bcd(((ang) bngVar).a), Boolean.TRUE));
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new r47(bv3.J(((qzg) obj3).m((dh7) ((et5) obj2).b())));
            case 14:
                ((a0h) obj3).d.j((f0h) obj2);
                return woiVar;
            case 15:
                ef8 ef8Var = DriveBackupWorker.j;
                ae0.p(2, ((DriveBackupWorker) obj3).a, (String) obj2);
                return woiVar;
            case 16:
                b41 b41Var = (b41) obj3;
                String str2 = ((ni4) obj2).a;
                b41Var.getClass();
                n5g n5gVar = b41Var.c;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, uj4.a((uj4) value, null, null, null, false, str2, false, false, null, 239)));
                return woiVar;
            case 17:
                Context context = (Context) obj3;
                context.getClass();
                Uri uriC = FileProvider.b(0, context, context.getPackageName() + ".fileprovider").c((File) obj2);
                uriC.getClass();
                a7e.b1(context, uriC);
                return woiVar;
            case 18:
                ((zy) ((lsi) obj3)).a(((z9e) obj2).b);
                return woiVar;
            case 19:
                ((gt5) obj3).j((ym4) obj2);
                return woiVar;
            case 20:
                ((gt5) obj3).j(Integer.valueOf(((zwh) obj2).b));
                return woiVar;
            case 21:
                ((gt5) obj3).j((rxc) obj2);
                return woiVar;
            case 22:
                ((gt5) obj3).j(((w1g) obj2).a);
                return woiVar;
            case 23:
                ((gy0) obj3).n(((List) obj2).size());
                return woiVar;
            case 24:
                e1g e1gVar2 = (e1g) obj3;
                gt5 gt5Var = (gt5) obj2;
                if (e1gVar2 != null) {
                    ((e04) e1gVar2).a();
                }
                gt5Var.j(q55.a);
                return woiVar;
            case 25:
                ((gt5) obj3).j((e75) obj2);
                return woiVar;
            case 26:
                ((gt5) obj3).j(new m55((g75) obj2));
                return woiVar;
            case 27:
                ((gt5) obj3).j((uc2) obj2);
                return woiVar;
            case 28:
                bs.C((AppWidgetManager) obj3, (Context) obj2);
                return woiVar;
            default:
                e4a e4aVar = (e4a) obj2;
                Set set = (Set) e4aVar.getValue();
                int i9 = ((oa4) obj3).a;
                e4aVar.setValue(set.contains(Integer.valueOf(i9)) ? cce.k0((Set) e4aVar.getValue(), Integer.valueOf(i9)) : cce.o0((Set) e4aVar.getValue(), Integer.valueOf(i9)));
                return woiVar;
        }
    }
}
