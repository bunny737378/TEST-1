package defpackage;

import android.view.ActionMode;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class mu implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.jd4
    public final void a() {
        p4g p4gVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y64 y64Var = (y64) obj;
                y64Var.dismiss();
                y64Var.z.e();
                break;
            case 1:
                nnb nnbVar = (nnb) obj;
                nnbVar.e();
                nnbVar.setTag(R.id.view_tree_lifecycle_owner, null);
                nnbVar.setTag(R.id.view_tree_navigation_event_dispatcher_owner, null);
                nnbVar.I.removeViewImmediate(nnbVar);
                c6a navigationEventDispatcher = nnbVar.getNavigationEventDispatcher();
                navigationEventDispatcher.d();
                boolean z = true;
                navigationEventDispatcher.b = true;
                je0 je0Var = new je0();
                je0Var.addLast(navigationEventDispatcher);
                while (!je0Var.isEmpty()) {
                    c6a c6aVar = (c6a) je0Var.removeFirst();
                    c6aVar.b = z;
                    q3a q3aVar = c6aVar.f;
                    q3a q3aVar2 = c6aVar.g;
                    q3a q3aVar3 = c6aVar.e;
                    Object[] objArr = q3aVar3.b;
                    long[] jArr = q3aVar3.c;
                    int i = q3aVar3.e;
                    while (i != Integer.MAX_VALUE) {
                        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
                        je0Var.addLast((c6a) objArr[i]);
                        i = i2;
                    }
                    q3a q3aVarY = xg7.Y(q3aVar2);
                    Object[] objArr2 = q3aVarY.b;
                    long[] jArr2 = q3aVarY.c;
                    int i3 = q3aVarY.e;
                    while (i3 != Integer.MAX_VALUE) {
                        int i4 = (int) ((jArr2[i3] >> 31) & 2147483647L);
                        l6a l6aVar = (l6a) objArr2[i3];
                        m6a m6aVar = navigationEventDispatcher.d;
                        m6aVar.getClass();
                        l6aVar.getClass();
                        m6aVar.k.h(l6aVar);
                        m6aVar.j.h(l6aVar);
                        m6aVar.i.h(l6aVar);
                        l6aVar.a = null;
                        l6aVar.b = false;
                        l6aVar.d();
                        i3 = i4;
                    }
                    q3aVar2.b();
                    q3a q3aVarY2 = xg7.Y(q3aVar);
                    Object[] objArr3 = q3aVarY2.b;
                    long[] jArr3 = q3aVarY2.c;
                    int i5 = q3aVarY2.e;
                    while (i5 != Integer.MAX_VALUE) {
                        int i6 = (int) ((jArr3[i5] >> 31) & 2147483647L);
                        ((e6a) objArr3[i5]).h();
                        i5 = i6;
                    }
                    q3aVar.b();
                    q3aVar3.b();
                    z = true;
                }
                break;
            case 2:
                fy fyVar = (fy) obj;
                pzf pzfVar = fyVar.e;
                pzfVar.f();
                pzfVar.a();
                ActionMode actionMode = fyVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                fyVar.h = null;
                break;
            case 3:
                ((tme) obj).e();
                break;
            case 4:
                pe1 pe1Var = (pe1) ((re1) obj).c.getValue();
                if (pe1Var != null) {
                    pe1Var.close();
                }
                break;
            case 5:
                s3h s3hVar = (s3h) obj;
                i0h i0hVar = s3hVar.d.a;
                if (i0hVar != null && (p4gVar = i0hVar.M) != null) {
                    p4gVar.l(null);
                    i0hVar.M = null;
                }
                s3hVar.j = null;
                break;
            case 6:
                fy1 fy1Var = ((lqh) obj).d;
                if (fy1Var != null) {
                    fy1Var.a(null);
                }
                break;
            case 7:
                c4b c4bVar = (c4b) obj;
                if (c4bVar != null) {
                    c4bVar.i(c4bVar.h() - 1);
                }
                break;
            case 8:
                ((z2h) obj).m();
                break;
            case 9:
                cq9 cq9Var = (cq9) obj;
                cq9Var.dismiss();
                cq9Var.A.e();
                break;
            case 10:
                ((qoc) obj).q.a();
                break;
            default:
                ((e4a) obj).setValue(Boolean.FALSE);
                break;
        }
    }
}
