package com.goodwill.base.ui;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.menu.MenuConfiguration;
import com.vaadin.flow.server.menu.MenuEntry;
import com.vaadin.flow.theme.lumo.LumoUtility;

import static com.vaadin.flow.theme.lumo.LumoUtility.*;

@Layout
public final class MainLayout extends AppLayout {

    public MainLayout() {
        setPrimarySection(Section.NAVBAR);
        addToNavbar(createTopBar());
    }
    private HorizontalLayout createTopBar() {
// Logo & Brand
        //Image logo = new Image("images/logos/leaf.svg", "Brand");
        //logo.setWidth("28px");
        Span brand = new Span("GoodWill");
        brand.addClassNames(LumoUtility.FontSize.XLARGE,
                LumoUtility.FontWeight.SEMIBOLD);
        HorizontalLayout left = new HorizontalLayout(brand);
        left.setAlignItems(FlexComponent.Alignment.CENTER);
        left.addClassNames(LumoUtility.Gap.SMALL);
// Nav items (mimicking spring.io sections)
        MenuBar menu = new MenuBar();
        menu.addItem(new Anchor("#projects", "Projects"));
        menu.addItem(new Anchor("#guides", "Guides"));
        menu.addItem(new Anchor("#commercial", "Commercial"));
        menu.addItem(new Anchor("#about", "About"));
// CTA Buttons
        Button docs = new Button("Docs");
        docs.addClassNames("pill");
        docs.getElement().setAttribute("theme", "primary");
        Button getStarted = new Button("Get Started");
        getStarted.addClassNames("pill", "accent");
        HorizontalLayout right = new HorizontalLayout(menu, docs, getStarted);
        right.setAlignItems(FlexComponent.Alignment.CENTER);
        right.addClassNames(LumoUtility.Gap.MEDIUM);
        HorizontalLayout bar = new HorizontalLayout(left, new Div(), right);
        bar.setWidthFull();
        bar.expand(bar.getComponentAt(1));
        bar.setAlignItems(FlexComponent.Alignment.CENTER);
        bar.addClassNames("topbar");
        return bar;
    }
}
