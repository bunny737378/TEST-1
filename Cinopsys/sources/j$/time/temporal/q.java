package j$.time.temporal;

import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.Chronology;
import j$.time.format.b0;
import j$.time.format.c0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements TemporalField {
    public static final p f = p.f(1, 7);
    public static final p g = p.g(0, 4, 6);
    public static final p h = p.g(0, 52, 54);
    public static final p i = p.g(1, 52, 53);
    public final String a;
    public final WeekFields b;
    public final TemporalUnit c;
    public final TemporalUnit d;
    public final p e;

    public q(String str, WeekFields weekFields, TemporalUnit temporalUnit, TemporalUnit temporalUnit2, p pVar) {
        this.a = str;
        this.b = weekFields;
        this.c = temporalUnit;
        this.d = temporalUnit2;
        this.e = pVar;
    }

    public static int a(int i2, int i3) {
        return ((i3 - 1) + (i2 + 7)) / 7;
    }

    @Override // j$.time.temporal.TemporalField
    public final p B(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        TemporalUnit temporalUnit = this.d;
        if (temporalUnit == chronoUnit) {
            return this.e;
        }
        if (temporalUnit == ChronoUnit.MONTHS) {
            return f(temporalAccessor, ChronoField.DAY_OF_MONTH);
        }
        if (temporalUnit == ChronoUnit.YEARS) {
            return f(temporalAccessor, ChronoField.DAY_OF_YEAR);
        }
        if (temporalUnit == WeekFields.h) {
            return g(temporalAccessor);
        }
        if (temporalUnit == ChronoUnit.FOREVER) {
            return ChronoField.YEAR.b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + temporalUnit + ", this: " + this);
    }

    @Override // j$.time.temporal.TemporalField
    public final TemporalAccessor H(Map map, b0 b0Var, c0 c0Var) {
        ChronoLocalDate chronoLocalDateB;
        ChronoLocalDate chronoLocalDateB2;
        ChronoLocalDate chronoLocalDateB3;
        HashMap map2 = (HashMap) map;
        long jLongValue = ((Long) map2.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        p pVar = this.e;
        WeekFields weekFields = this.b;
        TemporalUnit temporalUnit = this.d;
        if (temporalUnit == chronoUnit) {
            long jFloorMod = Math.floorMod((pVar.a(jLongValue, this) - 1) + (weekFields.getFirstDayOfWeek().getValue() - 1), 7) + 1;
            map2.remove(this);
            map2.put(ChronoField.DAY_OF_WEEK, Long.valueOf(jFloorMod));
            return null;
        }
        ChronoField chronoField = ChronoField.DAY_OF_WEEK;
        if (!map2.containsKey(chronoField)) {
            return null;
        }
        int iFloorMod = Math.floorMod(chronoField.b.a(((Long) map2.get(chronoField)).longValue(), chronoField) - weekFields.getFirstDayOfWeek().getValue(), 7) + 1;
        Chronology chronologyR = Chronology.r(b0Var);
        ChronoField chronoField2 = ChronoField.YEAR;
        if (!map2.containsKey(chronoField2)) {
            if ((temporalUnit != WeekFields.h && temporalUnit != ChronoUnit.FOREVER) || !map2.containsKey(weekFields.f) || !map2.containsKey(weekFields.e)) {
                return null;
            }
            q qVar = weekFields.f;
            int iA = qVar.e.a(((Long) map2.get(qVar)).longValue(), weekFields.f);
            if (c0Var == c0.LENIENT) {
                chronoLocalDateB = e(chronologyR, iA, 1, iFloorMod).b(Math.subtractExact(((Long) map2.get(weekFields.e)).longValue(), 1L), (TemporalUnit) chronoUnit);
            } else {
                q qVar2 = weekFields.e;
                ChronoLocalDate chronoLocalDateE = e(chronologyR, iA, qVar2.e.a(((Long) map2.get(qVar2)).longValue(), weekFields.e), iFloorMod);
                if (c0Var == c0.STRICT && c(chronoLocalDateE) != iA) {
                    j$.time.h.a("Strict mode rejected resolved date as it is in a different week-based-year");
                    return null;
                }
                chronoLocalDateB = chronoLocalDateE;
            }
            map2.remove(this);
            map2.remove(weekFields.f);
            map2.remove(weekFields.e);
            map2.remove(chronoField);
            return chronoLocalDateB;
        }
        int iA2 = chronoField2.b.a(((Long) map2.get(chronoField2)).longValue(), chronoField2);
        ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
        if (temporalUnit == chronoUnit2) {
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (map2.containsKey(chronoField3)) {
                long jLongValue2 = ((Long) map2.get(chronoField3)).longValue();
                long j = intExact;
                if (c0Var == c0.LENIENT) {
                    ChronoLocalDate chronoLocalDateB4 = chronologyR.P(iA2, 1, 1).b(Math.subtractExact(jLongValue2, 1L), (TemporalUnit) chronoUnit2);
                    int iB = b(chronoLocalDateB4);
                    int iH = chronoLocalDateB4.h(ChronoField.DAY_OF_MONTH);
                    chronoLocalDateB3 = chronoLocalDateB4.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j, a(h(iH, iB), iH)), 7L), iFloorMod - b(chronoLocalDateB4)), (TemporalUnit) ChronoUnit.DAYS);
                } else {
                    ChronoLocalDate chronoLocalDateP = chronologyR.P(iA2, chronoField3.b.a(jLongValue2, chronoField3), 1);
                    long jA = pVar.a(j, this);
                    int iB2 = b(chronoLocalDateP);
                    int iH2 = chronoLocalDateP.h(ChronoField.DAY_OF_MONTH);
                    ChronoLocalDate chronoLocalDateB5 = chronoLocalDateP.b((((int) (jA - ((long) a(h(iH2, iB2), iH2)))) * 7) + (iFloorMod - b(chronoLocalDateP)), (TemporalUnit) ChronoUnit.DAYS);
                    if (c0Var == c0.STRICT && chronoLocalDateB5.j(chronoField3) != jLongValue2) {
                        j$.time.h.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    chronoLocalDateB3 = chronoLocalDateB5;
                }
                map2.remove(this);
                map2.remove(chronoField2);
                map2.remove(chronoField3);
                map2.remove(chronoField);
                return chronoLocalDateB3;
            }
        }
        if (temporalUnit != ChronoUnit.YEARS) {
            return null;
        }
        long j2 = intExact;
        ChronoLocalDate chronoLocalDateP2 = chronologyR.P(iA2, 1, 1);
        if (c0Var == c0.LENIENT) {
            int iB3 = b(chronoLocalDateP2);
            int iH3 = chronoLocalDateP2.h(ChronoField.DAY_OF_YEAR);
            chronoLocalDateB2 = chronoLocalDateP2.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j2, a(h(iH3, iB3), iH3)), 7L), iFloorMod - b(chronoLocalDateP2)), (TemporalUnit) ChronoUnit.DAYS);
        } else {
            long jA2 = pVar.a(j2, this);
            int iB4 = b(chronoLocalDateP2);
            int iH4 = chronoLocalDateP2.h(ChronoField.DAY_OF_YEAR);
            ChronoLocalDate chronoLocalDateB6 = chronoLocalDateP2.b((((int) (jA2 - ((long) a(h(iH4, iB4), iH4)))) * 7) + (iFloorMod - b(chronoLocalDateP2)), (TemporalUnit) ChronoUnit.DAYS);
            if (c0Var == c0.STRICT && chronoLocalDateB6.j(chronoField2) != iA2) {
                j$.time.h.a("Strict mode rejected resolved date as it is in a different year");
                return null;
            }
            chronoLocalDateB2 = chronoLocalDateB6;
        }
        map2.remove(this);
        map2.remove(chronoField2);
        map2.remove(chronoField);
        return chronoLocalDateB2;
    }

    @Override // j$.time.temporal.TemporalField
    public final long O(TemporalAccessor temporalAccessor) {
        int iC;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        TemporalUnit temporalUnit = this.d;
        if (temporalUnit == chronoUnit) {
            iC = b(temporalAccessor);
        } else if (temporalUnit == ChronoUnit.MONTHS) {
            int iB = b(temporalAccessor);
            int iH = temporalAccessor.h(ChronoField.DAY_OF_MONTH);
            iC = a(h(iH, iB), iH);
        } else if (temporalUnit == ChronoUnit.YEARS) {
            int iB2 = b(temporalAccessor);
            int iH2 = temporalAccessor.h(ChronoField.DAY_OF_YEAR);
            iC = a(h(iH2, iB2), iH2);
        } else if (temporalUnit == WeekFields.h) {
            iC = d(temporalAccessor);
        } else {
            if (temporalUnit != ChronoUnit.FOREVER) {
                throw new IllegalStateException("unreachable, rangeUnit: " + temporalUnit + ", this: " + this);
            }
            iC = c(temporalAccessor);
        }
        return iC;
    }

    @Override // j$.time.temporal.TemporalField
    public final Temporal U(Temporal temporal, long j) {
        int iA = this.e.a(j, this);
        int iH = temporal.h(this);
        if (iA == iH) {
            return temporal;
        }
        if (this.d != ChronoUnit.FOREVER) {
            return temporal.b(iA - iH, this.c);
        }
        WeekFields weekFields = this.b;
        return e(Chronology.r(temporal), (int) j, temporal.h(weekFields.e), temporal.h(weekFields.c));
    }

    public final int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.h(ChronoField.DAY_OF_WEEK) - this.b.getFirstDayOfWeek().getValue(), 7) + 1;
    }

    public final int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(ChronoField.YEAR);
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        int iH2 = temporalAccessor.h(chronoField);
        int iH3 = h(iH2, iB);
        int iA = a(iH3, iH2);
        if (iA == 0) {
            return iH - 1;
        }
        return iA >= a(iH3, ((int) temporalAccessor.k(chronoField).d) + this.b.b) ? iH + 1 : iH;
    }

    public final int d(TemporalAccessor temporalAccessor) {
        int iA;
        int iB = b(temporalAccessor);
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        int iH = temporalAccessor.h(chronoField);
        int iH2 = h(iH, iB);
        int iA2 = a(iH2, iH);
        if (iA2 == 0) {
            return d(Chronology.r(temporalAccessor).I(temporalAccessor).d(iH, (TemporalUnit) ChronoUnit.DAYS));
        }
        return (iA2 <= 50 || iA2 < (iA = a(iH2, ((int) temporalAccessor.k(chronoField).d) + this.b.b))) ? iA2 : (iA2 - iA) + 1;
    }

    public final ChronoLocalDate e(Chronology chronology, int i2, int i3, int i4) {
        ChronoLocalDate chronoLocalDateP = chronology.P(i2, 1, 1);
        int iH = h(1, b(chronoLocalDateP));
        return chronoLocalDateP.b(((Math.min(i3, a(iH, chronoLocalDateP.T() + this.b.b) - 1) - 1) * 7) + (i4 - 1) + (-iH), (TemporalUnit) ChronoUnit.DAYS);
    }

    public final p f(TemporalAccessor temporalAccessor, ChronoField chronoField) {
        int iH = h(temporalAccessor.h(chronoField), b(temporalAccessor));
        p pVarK = temporalAccessor.k(chronoField);
        return p.f(a(iH, (int) pVarK.a), a(iH, (int) pVarK.d));
    }

    public final p g(TemporalAccessor temporalAccessor) {
        ChronoField chronoField = ChronoField.DAY_OF_YEAR;
        if (!temporalAccessor.i(chronoField)) {
            return h;
        }
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(chronoField);
        int iH2 = h(iH, iB);
        int iA = a(iH2, iH);
        if (iA == 0) {
            return g(Chronology.r(temporalAccessor).I(temporalAccessor).d(iH + 7, (TemporalUnit) ChronoUnit.DAYS));
        }
        int i2 = (int) temporalAccessor.k(chronoField).d;
        int iA2 = a(iH2, this.b.b + i2);
        return iA >= iA2 ? g(Chronology.r(temporalAccessor).I(temporalAccessor).b((i2 - iH) + 8, (TemporalUnit) ChronoUnit.DAYS)) : p.f(1L, iA2 - 1);
    }

    public final int h(int i2, int i3) {
        int iFloorMod = Math.floorMod(i2 - i3, 7);
        return iFloorMod + 1 > this.b.b ? 7 - iFloorMod : -iFloorMod;
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }

    @Override // j$.time.temporal.TemporalField
    public final p range() {
        return this.e;
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean s(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.i(ChronoField.DAY_OF_WEEK)) {
            return false;
        }
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        TemporalUnit temporalUnit = this.d;
        if (temporalUnit == chronoUnit) {
            return true;
        }
        if (temporalUnit == ChronoUnit.MONTHS) {
            return temporalAccessor.i(ChronoField.DAY_OF_MONTH);
        }
        if (temporalUnit == ChronoUnit.YEARS) {
            return temporalAccessor.i(ChronoField.DAY_OF_YEAR);
        }
        if (temporalUnit == WeekFields.h) {
            return temporalAccessor.i(ChronoField.DAY_OF_YEAR);
        }
        if (temporalUnit == ChronoUnit.FOREVER) {
            return temporalAccessor.i(ChronoField.YEAR);
        }
        return false;
    }

    public final String toString() {
        return this.a + "[" + this.b.toString() + "]";
    }
}
