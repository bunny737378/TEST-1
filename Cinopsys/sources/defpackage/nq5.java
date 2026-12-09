package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class nq5 implements LayoutInflater.Factory2 {
    public final wq5 q;

    public nq5(wq5 wq5Var) {
        this.q = wq5Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        cr5 cr5VarF;
        boolean zEquals = mq5.class.getName().equals(str);
        wq5 wq5Var = this.q;
        if (zEquals) {
            return new mq5(context, attributeSet, wq5Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, npc.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = iq5.class.isAssignableFrom(rq5.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    iq5 iq5VarA = resourceId != -1 ? wq5Var.A(resourceId) : null;
                    if (iq5VarA == null && string != null) {
                        gy0 gy0Var = wq5Var.c;
                        ArrayList arrayList = (ArrayList) gy0Var.t;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                iq5 iq5Var = (iq5) arrayList.get(size);
                                if (iq5Var != null && string.equals(iq5Var.P)) {
                                    iq5VarA = iq5Var;
                                    break;
                                }
                                size--;
                            } else {
                                Iterator it = ((HashMap) gy0Var.u).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        iq5VarA = null;
                                        break;
                                    }
                                    cr5 cr5Var = (cr5) it.next();
                                    if (cr5Var != null) {
                                        iq5 iq5VarJ = cr5Var.j();
                                        if (string.equals(iq5VarJ.P)) {
                                            iq5VarA = iq5VarJ;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (iq5VarA == null && id != -1) {
                        iq5VarA = wq5Var.A(id);
                    }
                    if (iq5VarA == null) {
                        rq5 rq5VarC = wq5Var.C();
                        context.getClassLoader();
                        iq5VarA = iq5.x(rq5VarC.a.t.v, attributeValue);
                        iq5VarA.E = true;
                        iq5VarA.N = resourceId != 0 ? resourceId : id;
                        iq5VarA.O = id;
                        iq5VarA.P = string;
                        iq5VarA.F = true;
                        iq5VarA.J = wq5Var;
                        kq5 kq5Var = wq5Var.t;
                        iq5VarA.K = kq5Var;
                        Context context2 = kq5Var.v;
                        iq5VarA.J();
                        cr5VarF = wq5Var.a(iq5VarA);
                        if (wq5.F(2)) {
                            Log.v("FragmentManager", "Fragment " + iq5VarA + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (iq5VarA.F) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        iq5VarA.F = true;
                        iq5VarA.J = wq5Var;
                        kq5 kq5Var2 = wq5Var.t;
                        iq5VarA.K = kq5Var2;
                        Context context3 = kq5Var2.v;
                        iq5VarA.J();
                        cr5VarF = wq5Var.f(iq5VarA);
                        if (wq5.F(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + iq5VarA + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    fr5.d(iq5VarA, viewGroup);
                    iq5VarA.V = viewGroup;
                    cr5VarF.k();
                    cr5VarF.i();
                    ds.r(lra.p("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
