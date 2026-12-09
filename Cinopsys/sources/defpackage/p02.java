package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class p02 extends jk9 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View F;
    public View G;
    public int H;
    public boolean I;
    public boolean J;
    public int K;
    public int L;
    public boolean N;
    public sk9 O;
    public ViewTreeObserver P;
    public kk9 Q;
    public boolean R;
    public final Context t;
    public final int u;
    public final int v;
    public final boolean w;
    public final Handler x;
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final k80 A = new k80(this, (byte) 2);
    public final m02 B = new m02(this, (byte) 0);
    public final vjk C = new vjk(this);
    public int D = 0;
    public int E = 0;
    public boolean M = false;

    public p02(Context context, View view, int i, boolean z) {
        this.t = context;
        this.F = view;
        this.v = i;
        this.w = z;
        this.H = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.u = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = new Handler();
    }

    @Override // defpackage.tk9
    public final void a(uj9 uj9Var, boolean z) {
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (uj9Var == ((o02) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((o02) arrayList.get(i2)).b.d(false);
            }
            o02 o02Var = (o02) arrayList.remove(i);
            uj9 uj9Var2 = o02Var.b;
            nk9 nk9Var = o02Var.a;
            e80 e80Var = nk9Var.Q;
            uj9Var2.s(this);
            if (this.R) {
                e80Var.setExitTransition(null);
                e80Var.setAnimationStyle(0);
            }
            nk9Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.H = ((o02) arrayList.get(size2 - 1)).c;
            } else {
                this.H = this.F.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((o02) arrayList.get(0)).b.d(false);
                    return;
                }
                return;
            }
            dismiss();
            sk9 sk9Var = this.O;
            if (sk9Var != null) {
                sk9Var.a(uj9Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.P;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.P.removeGlobalOnLayoutListener(this.A);
                }
                this.P = null;
            }
            this.G.removeOnAttachStateChangeListener(this.B);
            this.Q.onDismiss();
        }
    }

    @Override // defpackage.q1f
    public final boolean b() {
        ArrayList arrayList = this.z;
        return arrayList.size() > 0 && ((o02) arrayList.get(0)).a.Q.isShowing();
    }

    @Override // defpackage.tk9
    public final boolean c(qdg qdgVar) {
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o02 o02Var = (o02) obj;
            if (qdgVar == o02Var.b) {
                o02Var.a.u.requestFocus();
                return true;
            }
        }
        if (!qdgVar.hasVisibleItems()) {
            return false;
        }
        l(qdgVar);
        sk9 sk9Var = this.O;
        if (sk9Var != null) {
            sk9Var.n(qdgVar);
        }
        return true;
    }

    @Override // defpackage.tk9
    public final boolean d() {
        return false;
    }

    @Override // defpackage.q1f
    public final void dismiss() {
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        if (size > 0) {
            o02[] o02VarArr = (o02[]) arrayList.toArray(new o02[size]);
            for (int i = size - 1; i >= 0; i--) {
                o02 o02Var = o02VarArr[i];
                if (o02Var.a.Q.isShowing()) {
                    o02Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.tk9
    public final void f(sk9 sk9Var) {
        this.O = sk9Var;
    }

    @Override // defpackage.q1f
    public final void g() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((uj9) obj);
        }
        arrayList.clear();
        View view = this.F;
        this.G = view;
        if (view != null) {
            boolean z = this.P == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.P = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.A);
            }
            this.G.addOnAttachStateChangeListener(this.B);
        }
    }

    @Override // defpackage.tk9
    public final void i() {
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((o02) obj).a.u.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((rj9) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.q1f
    public final dk4 j() {
        ArrayList arrayList = this.z;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((o02) lra.m(1, arrayList)).a.u;
    }

    @Override // defpackage.jk9
    public final void l(uj9 uj9Var) {
        uj9Var.c(this, this.t);
        if (b()) {
            u(uj9Var);
        } else {
            this.y.add(uj9Var);
        }
    }

    @Override // defpackage.jk9
    public final void n(View view) {
        if (this.F != view) {
            this.F = view;
            this.E = Gravity.getAbsoluteGravity(this.D, view.getLayoutDirection());
        }
    }

    @Override // defpackage.jk9
    public final void o(boolean z) {
        this.M = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        o02 o02Var;
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                o02Var = null;
                break;
            }
            o02Var = (o02) arrayList.get(i);
            if (!o02Var.a.Q.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (o02Var != null) {
            o02Var.b.d(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.jk9
    public final void p(int i) {
        if (this.D != i) {
            this.D = i;
            this.E = Gravity.getAbsoluteGravity(i, this.F.getLayoutDirection());
        }
    }

    @Override // defpackage.jk9
    public final void q(int i) {
        this.I = true;
        this.K = i;
    }

    @Override // defpackage.jk9
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.Q = (kk9) onDismissListener;
    }

    @Override // defpackage.jk9
    public final void s(boolean z) {
        this.N = z;
    }

    @Override // defpackage.jk9
    public final void t(int i) {
        this.J = true;
        this.L = i;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0161  */
    /* JADX WARN: Code duplicated, block: B:69:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final void u(uj9 uj9Var) {
        boolean z;
        int i;
        int i2;
        View childAt;
        o02 o02Var;
        int i3;
        int i4;
        int i5;
        int width;
        MenuItem item;
        rj9 rj9Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.t;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        rj9 rj9Var2 = new rj9(uj9Var, layoutInflaterFrom, this.w, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.M) {
            rj9Var2.c = true;
        } else if (b()) {
            int size = uj9Var.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = uj9Var.getItem(i6);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i6++;
            }
            rj9Var2.c = z;
        }
        int iM = jk9.m(rj9Var2, context, this.u);
        nk9 nk9Var = new nk9(context, null, this.v);
        nk9Var.T = this.C;
        nk9Var.H = this;
        e80 e80Var = nk9Var.Q;
        e80Var.setOnDismissListener(this);
        nk9Var.G = this.F;
        nk9Var.D = this.E;
        nk9Var.P = true;
        e80Var.setFocusable(true);
        e80Var.setInputMethodMode(2);
        nk9Var.q(rj9Var2);
        nk9Var.r(iM);
        nk9Var.D = this.E;
        ArrayList arrayList = this.z;
        if (arrayList.size() > 0) {
            o02Var = (o02) lra.m(1, arrayList);
            uj9 uj9Var2 = o02Var.b;
            int size2 = uj9Var2.f.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size2) {
                    i2 = 0;
                    item = null;
                    break;
                }
                item = uj9Var2.getItem(i7);
                if (item.hasSubMenu()) {
                    i2 = 0;
                    if (uj9Var == item.getSubMenu()) {
                        break;
                    }
                }
                i7++;
            }
            if (item == null) {
                i = 1;
                childAt = null;
            } else {
                dk4 dk4Var = o02Var.a.u;
                ListAdapter adapter = dk4Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    rj9Var = (rj9) headerViewListAdapter.getWrappedAdapter();
                } else {
                    rj9Var = (rj9) adapter;
                    headersCount = i2;
                }
                int count = rj9Var.getCount();
                i = 1;
                int i8 = i2;
                while (true) {
                    if (i8 >= count) {
                        i8 = -1;
                        break;
                    } else if (item == rj9Var.getItem(i8)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                childAt = (i8 == -1 || (firstVisiblePosition = (i8 + headersCount) - dk4Var.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= dk4Var.getChildCount()) ? null : dk4Var.getChildAt(firstVisiblePosition);
            }
        } else {
            i = 1;
            i2 = 0;
            childAt = null;
            o02Var = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = nk9.U;
                if (method != null) {
                    try {
                        method.invoke(e80Var, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                ry.t(e80Var);
            }
            e80Var.setEnterTransition(null);
            dk4 dk4Var2 = ((o02) arrayList.get(arrayList.size() - 1)).a.u;
            int[] iArr = new int[2];
            dk4Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.G.getWindowVisibleDisplayFrame(rect);
            if (this.H == i) {
                if (dk4Var2.getWidth() + iArr[i2] + iM > rect.right) {
                    i3 = i2;
                } else {
                    i3 = 1;
                }
            } else if (iArr[i2] - iM < 0) {
                i3 = 1;
            } else {
                i3 = i2;
            }
            int i9 = i3 == 1 ? 1 : i2;
            this.H = i3;
            if (Build.VERSION.SDK_INT >= 26) {
                nk9Var.G = childAt;
                i5 = i2;
                i4 = i5;
            } else {
                int[] iArr2 = new int[2];
                this.F.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.E & 7) == 5) {
                    iArr2[i2] = this.F.getWidth() + iArr2[i2];
                    iArr3[i2] = childAt.getWidth() + iArr3[i2];
                }
                i4 = iArr3[i2] - iArr2[i2];
                i5 = iArr3[1] - iArr2[1];
            }
            if ((this.E & 5) == 5) {
                width = i9 != 0 ? i4 + iM : i4 - childAt.getWidth();
            } else {
                width = i9 != 0 ? i4 + childAt.getWidth() : i4 - iM;
            }
            nk9Var.x = width;
            nk9Var.C = true;
            nk9Var.B = true;
            nk9Var.m(i5);
        } else {
            if (this.I) {
                nk9Var.x = this.K;
            }
            if (this.J) {
                nk9Var.m(this.L);
            }
            Rect rect2 = this.q;
            nk9Var.O = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new o02(nk9Var, uj9Var, this.H));
        nk9Var.g();
        dk4 dk4Var3 = nk9Var.u;
        dk4Var3.setOnKeyListener(this);
        if (o02Var == null && this.N && uj9Var.m != null) {
            boolean z2 = i2;
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, dk4Var3, z2);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(z2);
            textView.setText(uj9Var.m);
            dk4Var3.addHeaderView(frameLayout, null, z2);
            nk9Var.g();
        }
    }
}
