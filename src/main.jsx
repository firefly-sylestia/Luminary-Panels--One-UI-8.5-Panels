import { Component, StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import TechSocDemo from './TechSocDemo.jsx'
class Boundary extends Component {
 constructor(props){super(props);this.state={error:false,message:''}}
 static getDerivedStateFromError(e){return {error:true,message:e?.message||'Unknown error'}}
 componentDidCatch(e,info){console.error(e,info)}
 render(){return this.state.error?<div style={{minHeight:'100svh',display:'grid',placeItems:'center',background:'#090d1f',color:'#fff'}}><div><h2>App failed to load</h2><p>{this.state.message}</p></div></div>:this.props.children}
}
const path=window.location.pathname.replace(/\\/+$/,'')
const demo=path==='/demo/techsoc'||new URLSearchParams(window.location.search).get('demo')==='techsoc'
if(demo){document.documentElement.classList.add('ts-demo-active');document.body.classList.add('ts-demo-active')}
const WebsiteFooter=()=> <footer style={{width:'100%',padding:'26px 20px 32px',display:'flex',justifyContent:'center',background:'#070916',borderTop:'1px solid rgba(255,255,255,.08)'}}><a href="/?demo=techsoc" style={{display:'inline-flex',alignItems:'center',gap:10,color:'rgba(232,240,255,.72)',fontSize:'.78rem',fontWeight:700,letterSpacing:'.08em',textDecoration:'none',textTransform:'uppercase',padding:'12px 16px',border:'1px solid rgba(136,240,255,.24)',borderRadius:999,transition:'color .2s,border-color .2s'}}>Explore TechSoc · IIIT Bhubaneswar <span aria-hidden="true">↗</span></a></footer>
createRoot(document.getElementById('root')).render(<StrictMode><Boundary>{demo?<TechSocDemo/>:<><App/><WebsiteFooter/></>}</Boundary></StrictMode>)
