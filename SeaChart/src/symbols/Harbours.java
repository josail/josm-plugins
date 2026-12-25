// License: GPL. For details, see LICENSE file.
package symbols;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;

import symbols.Symbols.Form;
import symbols.Symbols.Instr;
import symbols.Symbols.Scheme;
import symbols.Symbols.Symbol;

/**
 * @author Malcolm Herring
 */
public final class Harbours {
    private Harbours() {
        // Hide default constructor for utilities classes
    }

    // CHECKSTYLE.OFF: LineLength
    public static final Symbol Anchor = new Symbol();
    static {
        Anchor.add(new Instr(Form.BBOX, new Rectangle2D.Double(-60, -60, 120, 120)));
        Anchor.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Anchor.add(new Instr(Form.ELPS, new Ellipse2D.Double(-10, -59, 20, 20)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(23.0, -40.0); p.lineTo(23.0, -30.0); p.lineTo(6.0, -30.0); p.lineTo(7.0, 31.0); p.quadTo(21.0, 29.0, 31.0, 22.0);
        p.lineTo(27.0, 18.0); p.lineTo(52.0, 0.0); p.lineTo(45.0, 35.0); p.lineTo(37.0, 28.0); p.quadTo(25.0, 39.0, 7.0, 43.0); p.lineTo(6.0, 51.0);
        p.lineTo(-6.0, 51.0); p.lineTo(-7.0, 43.0); p.quadTo(-25.0, 39.0, -37.0, 28.0); p.lineTo(-45.0, 35.0); p.lineTo(-52.0, 0.0); p.lineTo(-27.0, 18.0);
        p.lineTo(-31.0, 22.0); p.quadTo(-21.0, 29.0, -7.0, 31.0); p.lineTo(-6.0, -30.0); p.lineTo(-23.0, -30.0); p.lineTo(-23.0, -40.0); p.closePath();
        Anchor.add(new Instr(Form.PGON, p));
    }

    public static final Symbol Yacht = new Symbol();
    static {
        Yacht.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-65.0, 50.0); p.curveTo(-36.0, 97.0, 36.0, 97.0, 65.0, 50.0); p.lineTo(3.0, 50.0); p.lineTo(3.0, 40.0); p.lineTo(55.0, 30.0);
        p.curveTo(32.0, 4.0, 25.0, -15.0, 26.0, -52.0); p.lineTo(1.5, -40.0); p.lineTo(1.0, -64.0); p.lineTo(-2.0, -64.0); p.lineTo(-4.0, 50.0); p.closePath();
        p.moveTo(-50.0, 45.0); p.curveTo(-55.0, 3.0, -37.0, -28.5, -7.0, -46.0); p.curveTo(-28.0, -15.0, -26.0, 11.0, -20.5, 30.0); p.closePath();
        Yacht.add(new Instr(Form.PGON, p));
    }

    /** Slender anchor of INT-1 N10 to N14, after N12.svg */
    public static final Symbol AnchorSlim = new Symbol();
    static {
        AnchorSlim.add(new Instr(Form.BBOX, new Rectangle2D.Double(-60, -60, 120, 120)));
        AnchorSlim.add(new Instr(Form.STRK, new BasicStroke(5.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        AnchorSlim.add(new Instr(Form.ELPS, new Ellipse2D.Double(-8, -56, 16, 16)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(3, -39); p.lineTo(3, -34); p.lineTo(18, -34); p.lineTo(18, -29); p.lineTo(3, -29); p.lineTo(4.3, 37);
        p.curveTo(15, 36, 24, 31, 31, 25); p.lineTo(27, 21); p.lineTo(43, 8.5); p.lineTo(39.5, 33); p.lineTo(34, 27.5); p.curveTo(26, 37, 15, 42.5, 4.3, 44); p.lineTo(3.6, 51);
        p.lineTo(-3.6, 51); p.lineTo(-4.3, 44); p.curveTo(-15, 42.5, -26, 37, -34, 27.5); p.lineTo(-39.5, 33); p.lineTo(-43, 8.5); p.lineTo(-27, 21); p.lineTo(-31, 25);
        p.curveTo(-24, 31, -15, 36, -4.3, 37); p.lineTo(-3, -29); p.lineTo(-18, -29); p.lineTo(-18, -34); p.lineTo(-3, -34); p.lineTo(-3, -39); p.closePath();
        AnchorSlim.add(new Instr(Form.PGON, p));
    }

    public static final Symbol Anchorage = new Symbol();
    static {
        Anchorage.add(new Instr(Form.SYMB, new Symbols.SubSymbol(Harbours.AnchorSlim, 0.95, 0, 4, null, null)));
    }

    public static final Symbol Bollard = new Symbol();
    static {
        Bollard.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Bollard.add(new Instr(Form.FILL, Color.white));
        Ellipse2D.Double s = new Ellipse2D.Double(-10, -10, 20, 20);
        Bollard.add(new Instr(Form.RSHP, s));
        Bollard.add(new Instr(Form.FILL, Color.black));
        Bollard.add(new Instr(Form.ELPS, s));
    }

    public static final Symbol CallPoint1 = new Symbol();
    static {
        CallPoint1.add(new Instr(Form.BBOX, new Rectangle2D.Double(-50, -50, 100, 100)));
        CallPoint1.add(new Instr(Form.STRK, new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER)));
        CallPoint1.add(new Instr(Form.FILL, Symbols.Msymb));
        CallPoint1.add(new Instr(Form.ELPS, new Ellipse2D.Double(-25, -25, 50, 50)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-16.0, -20.0); p.lineTo(0.0, -50.0); p.lineTo(16.0, -20.0);
        CallPoint1.add(new Instr(Form.PLIN, p));
    }

    public static final Symbol CallPoint2 = new Symbol();
    static {
        CallPoint2.add(new Instr(Form.BBOX, new Rectangle2D.Double(-50, -50, 100, 100)));
        CallPoint2.add(new Instr(Form.SYMB, new Symbols.SubSymbol(CallPoint1, 1.0, 0, 0, null, null)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-16.0, 20.0); p.lineTo(0.0, 50.0); p.lineTo(16.0, 20.0);
        CallPoint2.add(new Instr(Form.PLIN, p));
    }

    public static final Symbol ContainerCrane = new Symbol();
    static {
        ContainerCrane.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        ContainerCrane.add(new Instr(Form.RSHP, new Rectangle2D.Double(-15, -65, 30, 100)));
        ContainerCrane.add(new Instr(Form.RECT, new Rectangle2D.Double(-40, -12.5, 80, 25)));
    }

    public static final Symbol Customs = new Symbol();
    static {
        Customs.add(new Instr(Form.BBOX, new Rectangle2D.Double(-30, -30, 60, 60)));
        Customs.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER)));
        Customs.add(new Instr(Form.ELPS, new Ellipse2D.Double(-28, -28, 56, 56)));
        Customs.add(new Instr(Form.LINE, new Line2D.Double(-25, 5, 25, 5)));
        Customs.add(new Instr(Form.LINE, new Line2D.Double(-25, -5, 25, -5)));
    }

    public static final Symbol DeviationDolphin = new Symbol();
    static {
        DeviationDolphin.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-30.0, 0.0); p.lineTo(30.0, 0.0); p.moveTo(0.0, 0.0); p.lineTo(0.0, -40.0);
        p.moveTo(-20.0, 0.0); p.lineTo(-15.0, -32.0); p.lineTo(15.0, -32.0); p.lineTo(20.0, 0.0);
        DeviationDolphin.add(new Instr(Form.PLIN, p));
    }

    public static final Symbol DistanceI = new Symbol();
    static {
        DistanceI.add(new Instr(Form.STRK, new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        DistanceI.add(new Instr(Form.ELPS, new Ellipse2D.Double(-11, -11, 22, 22)));
    }

    public static final Symbol DistanceU = new Symbol();
    static {
        DistanceU.add(new Instr(Form.STRK, new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        DistanceU.add(new Instr(Form.FILL, Symbols.Msymb));
        DistanceU.add(new Instr(Form.ELPS, new Ellipse2D.Double(-11, -11, 22, 22)));
    }

    public static final Symbol Dolphin = new Symbol();
    static {
        Dolphin.add(new Instr(Form.STRK, new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Dolphin.add(new Instr(Form.FILL, new Color(0xffd400)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(3.8, -9.2); p.lineTo(9.2, -3.8); p.lineTo(9.2, 3.8); p.lineTo(3.8, 9.2);
        p.lineTo(-3.8, 9.2); p.lineTo(-9.2, 3.8); p.lineTo(-9.2, -3.8); p.lineTo(-3.8, -9.2); p.closePath();
        Dolphin.add(new Instr(Form.PGON, p));
        Dolphin.add(new Instr(Form.FILL, Color.black));
        Dolphin.add(new Instr(Form.PLIN, p));
    }

    public static final Symbol Explosives = new Symbol();
    static {
        Explosives.add(new Instr(Form.BBOX, new Rectangle2D.Double(-30, -30, 60, 60)));
        Explosives.add(new Instr(Form.RSHP, new Ellipse2D.Double(-5, 25, 10, 10)));
        Explosives.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-10, 20); p.lineTo(-13, 17); p.lineTo(-13, 8);
        p.moveTo(0, 10); p.lineTo(0, 0); p.lineTo(-8, -10);
        p.moveTo(10, 17); p.lineTo(18, -10); p.lineTo(10, -20);
        Explosives.add(new Instr(Form.PLIN, p));
    }

    /** Flame of the dangerous cargo anchorage (INT-1 N12.7), after N12.7.svg */
    public static final Symbol Flame = new Symbol();
    static {
        Flame.add(new Instr(Form.BBOX, new Rectangle2D.Double(-18, -39, 36, 78)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(4.9, -38.7); p.curveTo(-7.6, -28, -12.1, -18.7, -10, -10.1); p.curveTo(-7, -2.5, 3.3, 6, 3.3, 6); p.curveTo(3.3, 6, 18.5, 25.7, 8.6, 36.1);
        p.curveTo(19.7, 27.1, 18.2, 11.4, 16.3, 0.7); p.curveTo(11.9, -9.5, 10.2, -10.6, 3.8, -18); p.curveTo(3.8, -18, -1.1, -23.4, 4.9, -38.7); p.closePath();
        p.moveTo(7.6, 37.8); p.curveTo(5.1, 32.8, 1.1, 26.7, -0.5, 23.3); p.curveTo(-3.7, 19.2, -3.6, 18.6, -9.5, 16.6); p.curveTo(-13.8, 16.6, -17.7, 7.9, -17.7, 7.9);
        p.curveTo(-17.7, 7.9, -17, 19.8, -14.7, 24.5); p.curveTo(-11.8, 28.9, -9.3, 30.4, -5.1, 31.4); p.curveTo(-2.1, 31.4, 3.3, 34.6, 7.6, 37.8); p.closePath();
        Flame.add(new Instr(Form.PGON, p));
    }

    /** Quarantine anchorage (INT-1 N12.8), after N12.8.svg */
    public static final Symbol Quarantine = new Symbol();
    static {
        Quarantine.add(new Instr(Form.BBOX, new Rectangle2D.Double(-38, -38, 76, 76)));
        Quarantine.add(new Instr(Form.STRK, new BasicStroke(4.2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Quarantine.add(new Instr(Form.ELPS, new Ellipse2D.Double(-35.7, -35.7, 71.4, 71.4)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-35, -8); p.lineTo(-8, -8); p.lineTo(-8, -35); p.moveTo(8, -35); p.lineTo(8, -8); p.lineTo(35, -8);
        p.moveTo(35, 8); p.lineTo(8, 8); p.lineTo(8, 35); p.moveTo(-8, 35); p.lineTo(-8, 8); p.lineTo(-35, 8);
        Quarantine.add(new Instr(Form.PLIN, p));
    }

    public static final Symbol Fishing = new Symbol();
    static {
        Fishing.add(new Instr(Form.STRK, new BasicStroke(10, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Fishing.add(new Instr(Form.FILL, Symbols.Msymb));
        Fishing.add(new Instr(Form.EARC, new Arc2D.Double(-50, -50, 100, 100, 15, 140, Arc2D.OPEN)));
        Fishing.add(new Instr(Form.EARC, new Arc2D.Double(-50, -50, 100, 100, -15, -140, Arc2D.OPEN)));
        Path2D.Double p = new Path2D.Double(); p.setWindingRule(GeneralPath.WIND_EVEN_ODD);
        p.moveTo(-24, 3); p.curveTo(12, 24, 30, 15, 48, 0); p.curveTo(30, -15, 12, -24, -24, -3);
        p.lineTo(-45, -15); p.quadTo(-48, 0, -45, 15); p.closePath();
        p.moveTo(25, 0); p.curveTo(25, 6, 34, 6, 34, 0); p.curveTo(34, -6, 25, -6, 25, 0); p.closePath();
        Fishing.add(new Instr(Form.PGON, p));
    }

    public static final Symbol Harbour = new Symbol();
    static {
        Harbour.add(new Instr(Form.STRK, new BasicStroke(10, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Harbour.add(new Instr(Form.FILL, Symbols.Msymb));
        Harbour.add(new Instr(Form.ELPS, new Ellipse2D.Double(-50, -50, 100, 100)));
        Harbour.add(new Instr(Form.SYMB, new Symbols.SubSymbol(Harbours.Anchor, 0.6, 0, 0, new Scheme(Symbols.Msymb), null)));
    }

    public static final Symbol HarbourMaster = new Symbol();
    static {
        HarbourMaster.add(new Instr(Form.BBOX, new Rectangle2D.Double(-30, -30, 60, 60)));
        HarbourMaster.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        HarbourMaster.add(new Instr(Form.ELPS, new Ellipse2D.Double(-24, -28, 48, 56)));
        HarbourMaster.add(new Instr(Form.SYMB, new Symbols.SubSymbol(Harbours.Anchor, 0.4, 0, 0, null, null)));
    }

    public static final Symbol Hospital = new Symbol();
    static {
        Hospital.add(new Instr(Form.BBOX, new Rectangle2D.Double(-30, -30, 60, 60)));
        Hospital.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER)));
        Hospital.add(new Instr(Form.ELPS, new Ellipse2D.Double(-28, -28, 56, 56)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-26, -5); p.lineTo(-5, -5); p.lineTo(-5, -25); p.moveTo(5, -25); p.lineTo(5, -5); p.lineTo(25, -5);
        p.moveTo(-25, 5); p.lineTo(-5, 5); p.lineTo(-5, 25); p.moveTo(5, 25); p.lineTo(5, 5); p.lineTo(25, 5);
        Hospital.add(new Instr(Form.PLIN, p));
    }

    public static final Symbol LandingSteps = new Symbol();
    static {
        LandingSteps.add(new Instr(Form.FILL, Symbols.Msymb));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-20, -10); p.lineTo(10, 20); p.lineTo(20, 20); p.lineTo(20, 10);
        p.lineTo(10, 10); p.lineTo(10, 0); p.lineTo(0, 0); p.lineTo(0, -10); p.lineTo(-10, -10); p.lineTo(-10, -20); p.lineTo(-20, -20); p.closePath();
        LandingSteps.add(new Instr(Form.PGON, p));
    }

    public static final Symbol Marina = new Symbol();
    static {
        Marina.add(new Instr(Form.STRK, new BasicStroke(10, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Marina.add(new Instr(Form.FILL, Symbols.Msymb));
        Marina.add(new Instr(Form.EARC, new Arc2D.Double(-50.0, -50.0, 100.0, 100.0, 215.0, -250.0, Arc2D.OPEN)));
        Marina.add(new Instr(Form.SYMB, new Symbols.SubSymbol(Harbours.Yacht, 0.6, 0, 0, new Scheme(Symbols.Msymb), null)));
    }

    public static final Symbol MarinaNF = new Symbol();
    static {
        MarinaNF.add(new Instr(Form.SYMB, new Symbols.SubSymbol(Harbours.Yacht, 0.6, 0, 0, new Scheme(Symbols.Msymb), null)));
    }

    public static final Symbol Pilot = new Symbol();
    static {
        Pilot.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Pilot.add(new Instr(Form.FILL, new Color(0xd400d4)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-15, 0); p.lineTo(0, -56); p.lineTo(15, 0); p.lineTo(0, 56); p.closePath();
        Pilot.add(new Instr(Form.PGON, p));
        Pilot.add(new Instr(Form.ELPS, new Ellipse2D.Double(-58, -58, 116, 116)));
    }

    public static final Symbol PortCrane = new Symbol();
    static {
        PortCrane.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        PortCrane.add(new Instr(Form.EARC, new Arc2D.Double(-36.0, -36.0, 72.0, 72.0, 70.0, -320.0, Arc2D.OPEN)));
        PortCrane.add(new Instr(Form.LINE, new Line2D.Double(0, 0, 0, -60)));
    }

    public static final Symbol Post = new Symbol();
    static {
        Post.add(new Instr(Form.RSHP, new Ellipse2D.Double(-10, -10, 20, 20)));
    }

    public static final Symbol Rescue = new Symbol();
    static {
        Rescue.add(new Instr(Form.BBOX, new Rectangle2D.Double(-20, -50, 40, 100)));
        Rescue.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        Path2D.Double p = new Path2D.Double(); p.moveTo(-11, 0); p.lineTo(0, -43); p.lineTo(11, 0); p.lineTo(0, 43); p.closePath();
        Rescue.add(new Instr(Form.PGON, p));
        Rescue.add(new Instr(Form.LINE, new Line2D.Double(-15, 0, 15, 0)));
    }

    public static final Symbol SignalStation = new Symbol();
    static {
        SignalStation.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        SignalStation.add(new Instr(Form.ELPS, new Ellipse2D.Double(-20, -20, 40, 40)));
        SignalStation.add(new Instr(Form.RSHP, new Ellipse2D.Double(-4, -4, 8, 8)));
    }

    public static final Symbol TideGauge = new Symbol();
    static {
        TideGauge.add(new Instr(Form.STRK, new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        TideGauge.add(new Instr(Form.ELPS, new Ellipse2D.Double(-10, -10, 20, 20)));
        TideGauge.add(new Instr(Form.LINE, new Line2D.Double(-10, 0, -30, 0)));
        TideGauge.add(new Instr(Form.LINE, new Line2D.Double(10, 0, 30, 0)));
        TideGauge.add(new Instr(Form.LINE, new Line2D.Double(0, -10, 0, -80)));
        TideGauge.add(new Instr(Form.STRK, new BasicStroke(4, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER)));
        TideGauge.add(new Instr(Form.LINE, new Line2D.Double(-15, -25, 15, -25)));
        TideGauge.add(new Instr(Form.LINE, new Line2D.Double(-25, -45, 25, -45)));
        TideGauge.add(new Instr(Form.LINE, new Line2D.Double(-15, -65, 15, -65)));
    }
}
