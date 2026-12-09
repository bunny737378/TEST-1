package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Toast;
import com.cinopsys.movieshows.R;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ryd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ryd(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((ryd) v((ja3) obj2, (Map) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((ryd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((ryd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((ryd) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 8:
                return ((ryd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 10:
                return ((ryd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 11:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 12:
                return ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((ryd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 15:
                ((ryd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((ryd) v((ja3) obj2, (List) obj)).x(woiVar);
                return woiVar;
            default:
                ((ryd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                return new ryd((Map) this.x, (l76) obj3, (e4a) obj2, ja3Var, (byte) 0);
            case 1:
                ryd rydVar = new ryd((byte) 1, ja3Var, (Context) obj3, (Bitmap) obj2);
                rydVar.x = obj;
                return rydVar;
            case 2:
                return new ryd((tme) this.x, (mzf) obj3, (e4a) obj2, ja3Var, (byte) 2);
            case 3:
                return new ryd((Context) this.x, (bze) obj3, (e4a) obj2, ja3Var, (byte) 3);
            case 4:
                ryd rydVar2 = new ryd((byte) 4, ja3Var, (bze) obj3, (nx4) obj2);
                rydVar2.x = obj;
                return rydVar2;
            case 5:
                ryd rydVar3 = new ryd((byte) 5, ja3Var, (t4f) obj3, (String) obj2);
                rydVar3.x = obj;
                return rydVar3;
            case 6:
                ryd rydVar4 = new ryd((byte) 6, ja3Var, (cof) obj3, (String) obj2);
                rydVar4.x = obj;
                return rydVar4;
            case 7:
                ryd rydVar5 = new ryd((byte) 7, ja3Var, (w0g) obj3, (l2d) obj2);
                rydVar5.x = obj;
                return rydVar5;
            case 8:
                ryd rydVar6 = new ryd((byte) 8, ja3Var, (w0g) obj3, (String) obj2);
                rydVar6.x = obj;
                return rydVar6;
            case 9:
                return new ryd((Integer) this.x, (et5) obj3, (c4b) obj2, ja3Var, (byte) 9);
            case 10:
                ryd rydVar7 = new ryd((byte) 10, ja3Var, (utg) obj3, (rmg) obj2);
                rydVar7.x = obj;
                return rydVar7;
            case 11:
                ryd rydVar8 = new ryd((byte) 11, ja3Var, (h1h) obj3, (omb) obj2);
                rydVar8.x = obj;
                return rydVar8;
            case 12:
                ryd rydVar9 = new ryd((byte) 12, ja3Var, (s3h) obj3, (omb) obj2);
                rydVar9.x = obj;
                return rydVar9;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ryd rydVar10 = new ryd((byte) 13, ja3Var, (wv0) obj3, (i4) obj2);
                rydVar10.x = obj;
                return rydVar10;
            case 14:
                return new ryd((p1d) this.x, (go) obj3, (rah) obj2, ja3Var, (byte) 14);
            case 15:
                return new ryd((bch) this.x, (ybh) obj3, (wch) obj2, ja3Var, (byte) 15);
            case 16:
                ryd rydVar11 = new ryd((byte) 16, ja3Var, (ArrayList) obj3, (m1d) obj2);
                rydVar11.x = obj;
                return rydVar11;
            default:
                ryd rydVar12 = new ryd((byte) 17, ja3Var, (mbj) obj3, (vnj) obj2);
                rydVar12.x = obj;
                return rydVar12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object acdVar;
        Object value;
        Object value2;
        kq2 kq2Var;
        byte b = 2;
        byte b2 = 0;
        ?? r4 = 0;
        byte b3 = 1;
        switch (this.w) {
            case 0:
                e4a e4aVar = (e4a) this.z;
                d26.N(obj);
                if (((Map) this.x) != null) {
                    zk4 zk4Var = syd.a;
                    if (e77.i((Boolean) e4aVar.getValue(), Boolean.TRUE)) {
                        ((l76) this.y).a(16);
                    }
                    e4aVar.setValue(null);
                }
                return woi.a;
            case 1:
                d26.N(obj);
                String strK = bs.k();
                ContentValues contentValues = new ContentValues();
                Bitmap bitmap = (Bitmap) this.z;
                contentValues.put("_display_name", strK);
                contentValues.put("mime_type", "image/png");
                contentValues.put("width", new Integer(bitmap.getWidth()));
                contentValues.put("height", new Integer(bitmap.getHeight()));
                if (Build.VERSION.SDK_INT >= 29) {
                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Cinopsys");
                    contentValues.put("is_pending", new Integer(1));
                } else {
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Cinopsys");
                    file.mkdirs();
                    contentValues.put("_data", new File(file, strK).getAbsolutePath());
                }
                ContentResolver contentResolver = ((Context) this.y).getContentResolver();
                try {
                    acdVar = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                boolean z = acdVar instanceof acd;
                Object obj2 = acdVar;
                if (z) {
                    obj2 = null;
                }
                Uri uri = (Uri) obj2;
                if (uri == null) {
                    return Boolean.FALSE;
                }
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                            outputStreamOpenOutputStream.close();
                            if (zCompress) {
                                if (Build.VERSION.SDK_INT >= 29) {
                                    ContentValues contentValues2 = new ContentValues();
                                    contentValues2.put("is_pending", new Integer(0));
                                    contentResolver.update(uri, contentValues2, null, null);
                                }
                                return Boolean.TRUE;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                nal.g(outputStreamOpenOutputStream, th2);
                                throw th3;
                            }
                        }
                    }
                } catch (IOException unused) {
                }
                contentResolver.delete(uri, null, null);
                return Boolean.FALSE;
            case 2:
                d26.N(obj);
                tme tmeVar = (tme) this.x;
                boolean zI = e77.i(((mzf) this.y).get(new Integer(((ome) ((e4a) this.z).getValue()).d)), Boolean.TRUE);
                n5g n5gVar = tmeVar.i;
                if (zI != ((ome) n5gVar.getValue()).H) {
                    while (true) {
                        Object value3 = n5gVar.getValue();
                        boolean z2 = zI;
                        if (!n5gVar.i(value3, ome.b((ome) value3, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, z2, null, false, false, null, null, null, null, null, null, false, null, false, -1, 16381))) {
                            zI = z2;
                        }
                    }
                }
                return woi.a;
            case 3:
                d26.N(obj);
                if (((nxe) ((e4a) this.z).getValue()).a) {
                    Toast.makeText((Context) this.x, R.string.rewatch_same_minute, 0).show();
                    n5g n5gVar2 = ((bze) this.y).W;
                    do {
                        value = n5gVar2.getValue();
                    } while (!n5gVar2.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -2, -1, -1, 67108863)));
                }
                return woi.a;
            case 4:
                Map map = (Map) this.x;
                d26.N(obj);
                n5g n5gVar3 = ((bze) this.y).W;
                nx4 nx4Var = (nx4) this.z;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, e77.i(bjb.g(nx4Var.a, map), Boolean.TRUE), null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -8193, -1, 67108863)));
                return woi.a;
            case 5:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = ((t4f) this.y).p;
                String str = (String) this.z;
                if (str == null) {
                    str = "";
                }
                t3aVar.e(qpbVar, str);
                return woi.a;
            case 6:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar2 = ((cof) this.y).b;
                String str2 = (String) this.z;
                t3aVar2.getClass();
                t3aVar2.f(qpbVar2, str2);
                return woi.a;
            case 7:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("DELETE FROM social_relationships WHERE relationship_type = ?");
                try {
                    jjdVarF0.A(1, w0g.a((l2d) this.z));
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            case 8:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM social_relationships WHERE relationship_type = ? AND user_slug = ?");
                try {
                    jjdVarF1.A(1, w0g.a(l2d.q));
                    jjdVarF1.A(2, (String) this.z);
                    int iP = dtk.p(jjdVarF1, "relationship_type");
                    int iP2 = dtk.p(jjdVarF1, "user_slug");
                    int iP3 = dtk.p(jjdVarF1, "username");
                    int iP4 = dtk.p(jjdVarF1, "display_name");
                    int iP5 = dtk.p(jjdVarF1, "avatar_url");
                    return jjdVarF1.Z() ? new x0g(w0g.b(jjdVarF1.L(iP)), jjdVarF1.L(iP2), jjdVarF1.L(iP3), jjdVarF1.isNull(iP4) ? null : jjdVarF1.L(iP4), jjdVarF1.isNull(iP5) ? null : jjdVarF1.L(iP5), ((int) jjdVarF1.getLong(dtk.p(jjdVarF1, "is_vip"))) != 0, jjdVarF1.L(dtk.p(jjdVarF1, "relationship_at")), jjdVarF1.getLong(dtk.p(jjdVarF1, "cached_at"))) : 0;
                } finally {
                    jjdVarF1.close();
                }
            case 9:
                c4b c4bVar = (c4b) this.z;
                d26.N(obj);
                if (((Integer) this.x) != null) {
                    fv7 fv7Var = bbg.a;
                    c4bVar.i(c4bVar.h() + 1);
                    ((et5) this.y).b();
                }
                return woi.a;
            case 10:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        SELECT DISTINCT backend_id FROM sync_queue\n        WHERE operation_type = ?\n    ");
                try {
                    jjdVarF2.A(1, ((rmg) this.z).name());
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList.add(jjdVarF2.L(0));
                    }
                    jjdVarF2.close();
                    return arrayList;
                } catch (Throwable th4) {
                    jjdVarF2.close();
                    throw th4;
                }
            case 11:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                h1h h1hVar = (h1h) this.y;
                s3h s3hVar = h1hVar.K;
                omb ombVar = (omb) this.z;
                ghe gheVar = new ghe((Object) s3hVar, (Object) h1hVar, (byte) 27);
                lc3 lc3Var = lc3.v;
                ja3 ja3Var = null;
                i53.A(hc3Var, null, lc3Var, new f1h(s3hVar, ombVar, ja3Var, b2), 1);
                i53.A(hc3Var, null, lc3Var, new y7a((Object) h1hVar, (Object) s3hVar, (Object) ombVar, (Object) gheVar, (ja3) null, (byte) 21), 1);
                i53.A(hc3Var, null, lc3Var, new ttg(s3hVar, ombVar, gheVar, ja3Var, (byte) 1), 1);
                return woi.a;
            case 12:
                hc3 hc3Var2 = (hc3) this.x;
                d26.N(obj);
                lc3 lc3Var2 = lc3.v;
                s3h s3hVar2 = (s3h) this.y;
                omb ombVar2 = (omb) this.z;
                i53.A(hc3Var2, null, lc3Var2, new f1h(s3hVar2, ombVar2, r4, b3), 1);
                i53.A(hc3Var2, null, lc3Var2, new f1h(s3hVar2, ombVar2, r4, b), 1);
                return i53.A(hc3Var2, null, lc3Var2, new f1h(ombVar2, s3hVar2, null), 1);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar3 = l7h.h;
                qpb qpbVarD = s06.d((wv0) this.y);
                String str3 = ((i4) this.z).q;
                t3aVar3.getClass();
                t3aVar3.f(qpbVarD, str3);
                return woi.a;
            case 14:
                rah rahVar = (rah) this.z;
                go goVar = (go) this.y;
                d26.N(obj);
                p1d p1dVar = (p1d) this.x;
                Boolean bool = p1dVar.a;
                Boolean bool2 = Boolean.TRUE;
                if (e77.i(bool, bool2)) {
                    goVar.c(rahVar.u.h());
                    goVar.q.a(rahVar.v.h());
                }
                p1dVar.a = bool2;
                return woi.a;
            case 15:
                d26.N(obj);
                bch bchVar = (bch) this.x;
                ybh ybhVar = (ybh) this.y;
                if (!e77.i(bchVar.k, ybhVar)) {
                    kfc kfcVar = bchVar.c;
                    if (kfcVar.a.a.g || !kfcVar.b.compareAndSet(0, 1)) {
                        bchVar.f.j(null);
                        ((wch) this.z).b.b0(Boolean.FALSE);
                    } else {
                        bchVar.k = ybhVar;
                        i53.A(bchVar.e, null, null, new epc((byte) 13, r4, bchVar, ybhVar), 3);
                        bchVar.d.b(new cq(ybhVar.a.name()));
                    }
                }
                return woi.a;
            case 16:
                List<dyc> list = (List) this.x;
                d26.N(obj);
                ArrayList arrayList2 = (ArrayList) this.y;
                for (dyc dycVar : list) {
                    yth ythVar = dycVar.c;
                    if (ythVar == null) {
                        kq2Var = null;
                    } else {
                        if (ythVar.a == 0) {
                            ythVar = null;
                        }
                        if (ythVar != null) {
                            long j = ythVar.a;
                            okb okbVar = iyc.t;
                            m7i m7iVar = dycVar.b;
                            String str4 = m7iVar != null ? m7iVar.a : null;
                            okbVar.getClass();
                            iyc iycVarL = okb.l(str4);
                            kq2Var = new kq2(j, iycVarL != null ? iycVarL.q : "like", dycVar.a);
                        } else {
                            kq2Var = null;
                        }
                    }
                    if (kq2Var != null) {
                        arrayList2.add(kq2Var);
                    }
                }
                m1d m1dVar = (m1d) this.z;
                m1dVar.q = list.size() + m1dVar.q;
                return woi.a;
            default:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                mbj mbjVar = (mbj) this.y;
                qpb qpbVar4 = mbjVar.t;
                vnj vnjVar = (vnj) this.z;
                Integer num = vnjVar != null ? vnjVar.a : null;
                if (num == null) {
                    t3aVar4.d(qpbVar4);
                } else {
                    t3aVar4.e(qpbVar4, num);
                }
                qpb qpbVar5 = mbjVar.u;
                Integer num2 = vnjVar != null ? vnjVar.b : null;
                if (num2 == null) {
                    t3aVar4.d(qpbVar5);
                } else {
                    t3aVar4.e(qpbVar5, num2);
                }
                qpb qpbVar6 = mbjVar.v;
                Integer num3 = vnjVar != null ? vnjVar.c : null;
                if (num3 == null) {
                    t3aVar4.d(qpbVar6);
                } else {
                    t3aVar4.e(qpbVar6, num3);
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ryd(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }
}
